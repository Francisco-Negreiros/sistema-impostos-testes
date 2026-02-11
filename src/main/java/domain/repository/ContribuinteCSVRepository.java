package domain.repository;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import domain.Contribuinte;
import domain.PessoaFisica;
import domain.PessoaJuridica;
import domain.TipoContribuinte;

public class ContribuinteCSVRepository {
    
    private static final String CAMINHO_ARQUIVO =
            "C:/dev/projetos/SistemaImpostosConsole/dados/contribuintes.csv";


    /* ================= SALVAR ================= */

    public void salvar(List<Contribuinte> contribuintes) {
        File file = new File(CAMINHO_ARQUIVO);

        file.getParentFile().mkdirs(); // garante pasta

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

            bw.write("TIPO,NOME,RENDA,EXTRA");
            bw.newLine();

            for (Contribuinte c : contribuintes) {
                bw.write(c.getTipo() + "," + c.getNome() + "," + c.getRendaAnual());

                if (c instanceof PessoaFisica pf) {
                    bw.write("," + pf.getGastosSaude());
                } else if (c instanceof PessoaJuridica pj) {
                    bw.write("," + pj.getNumeroFuncionarios());
                }

                bw.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar contribuintes", e);
        }
    }


    /* ================= CARREGAR ================= */

    public List<Contribuinte> carregar() {
        List<Contribuinte> contribuintes = new ArrayList<>();
        File file = new File(CAMINHO_ARQUIVO);

        if (!file.exists()) {
            return contribuintes;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String linha = br.readLine(); // pula header

            while ((linha = br.readLine()) != null) {
                String[] campos = linha.split(",");

                if (campos.length < 4) continue;
                
                TipoContribuinte tipo = TipoContribuinte.valueOf(campos[0].trim());
                String nome = campos[1];
                double renda = Double.parseDouble(campos[2].trim());

                if (tipo == TipoContribuinte.PESSOA_FISICA) {
                    double gastosSaude = Double.parseDouble(campos[3]);
                    contribuintes.add(new PessoaFisica(nome, renda, gastosSaude));
                } else {
                    int funcionarios = Integer.parseInt(campos[3].trim());
                    contribuintes.add(new PessoaJuridica(nome, renda, funcionarios));
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar contribuintes", e);
        }

        return contribuintes;
    }

}
