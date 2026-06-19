//import java.io.BufferedReader;
import java.io.*;
import java.util.*;


class Data {
    private int ano;
    private int mes;
    private int dia;
    
    // Construtor de Data
    public Data(int ano, int mes, int dia) {
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
    }

    // getters
    // setters

    /**
     * Retorna novo objeto Data extraido de String para ser atrelado a um Restaurante.
     * A String s possui formato ("YYYY-MM-DD").
     * @param s String contendo a data.
     * @return Novo objeto Data com valores da String.
     */
    public static Data parseData(String s) {
        Scanner sc = new Scanner(s);
        sc.useDelimiter("-");
        int ano = sc.nextInt();
        int mes = sc.nextInt();
        int dia = sc.nextInt();
        sc.close();
        Data d = new Data(ano, mes, dia);
        return d;
    }

    /**
     * Retorna String dos atibutos objeto no formato (DD-MM-YYYY).
     * @return String contendo a data.
     */
    public String formatar() {
        return String.format("%02d/%02d/%04d", this.dia, this.mes, this.ano);
    }
}

class Hora {
    private int hora;
    private int minuto;

    // Construtor de Hora
    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    // getters
    // setters

    /**
     * Retorna novo objeto Hora extraido de String para ser atrelado a um Restaurante.
     * A String s possui formato ("HH:mm").
     * @param s String contendo o horario.
     * @return Novo objeto Hora com valores da String.
     */
    public static Hora parseHora(String s) {
        Scanner sc = new Scanner(s);
        sc.useDelimiter(":");
        int hora = sc.nextInt();
        int minuto = sc.nextInt();
        sc.close();
        Hora h = new Hora(hora, minuto);
        return h;
    }

    /**
     * Retorna string do ojeto no formato (HH:mm).
     * @return String contendo horario
     */
    public String formatar() {
        return String.format("%02d:%02d", this.hora, this.minuto);
    }
}

class Restaurante {
    private int id;
    private String nome;
    private String cidade;
    private int capacidade;
    private double avaliacao;
    private String[] tiposCozinha;
    private int faixaPreco;
    private Hora horarioAbertura;
    private Hora horarioFechamento;
    private Data dataAbertura;
    private Boolean aberto;

    // Construtor de Restaurante
    public Restaurante(int id, String nome, String cidade, int capacidade, double avaliacao, String[] tiposCozinha, int faixaPreco, Hora horarioAbertura, Hora horarioFechamento, Data dataAbertura, Boolean aberto) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.capacidade = capacidade;
        this.avaliacao = avaliacao;
        this.tiposCozinha = tiposCozinha;
        this.faixaPreco = faixaPreco;
        this.horarioAbertura = horarioAbertura;
        this.horarioFechamento = horarioFechamento;
        this.dataAbertura = dataAbertura;
        this.aberto = aberto;
    }

    // getters
    public int getId() {
        return this.id;
    }
    public String getNome() {
        return this.nome;
    }
    public String getCidade() {
        return this.cidade;
    }
    public int getCapacidade() {
        return this.capacidade;
    }
    public double getAvaliacao() {
        return this.avaliacao;
    }
    public String[] tiposCozinha() {
        return this.tiposCozinha;
    }
    public int getPreco() {
        return this.faixaPreco;
    }
    public Hora getHorarioAbertura() {
        return this.horarioAbertura;
    }
    public Hora getHorarioFechamento() {
        return this.horarioFechamento;
    }
    public Data getDataAbertura() {
        return this.dataAbertura;
    }
    public Boolean getStatus() {
        return this.aberto;
    }
    // setters
    //--
    public int getAvaliacaoToInt() {
        double x = avaliacao*10;
        int y = (int)x;
        return y;
    }

    /**
     * Recebe String e retorna um novo objeto Restaurante correspondente.
     * A string possui o formato de dataset CSV. 
     * @param s String contendo os dados a serem lidos.
     * @return Novo objeto Restaurante contendo dados da String.
     */
    public static Restaurante parseRestaurante(String s) {
        String aux;
        Scanner sc = new Scanner(s);
        sc.useDelimiter(",");

        // leituras simples
        int id = sc.nextInt();
        String nome = sc.next();
        String cidade = sc.next();
        int capacidade = sc.nextInt();

        //double avaliacao = sc.nextDouble();
        aux = sc.next();
        double avaliacao = toDouble(aux);
        
        // leituras complexas
        aux = sc.next();
        String[] tiposCozinha = parseTiposCozinha(aux);

        // ler "$$$" e retorna a quantidade de '$'
        aux = sc.next();
        int faixaPreco = parseFaixaPreco(aux);

        // ler "HH:mm-HH:mm" e separa em dois "HH:mm"
        aux = sc.next();
        String[] tmp = splitHora(aux);
        Hora horarioAbertura = Hora.parseHora(tmp[0]);
        Hora horarioFechamento = Hora.parseHora(tmp[1]);

        // ler a data
        aux = sc.next();
        Data dataAbertura = Data.parseData(aux);

        // ler status "aberto" ou "fechado"
        aux = sc.next();
        Boolean aberto = parseStatus(aux);
        sc.close();

        Restaurante r = new Restaurante(id, nome, cidade, capacidade, avaliacao, tiposCozinha, faixaPreco, horarioAbertura, horarioFechamento, dataAbertura, aberto);
        return r;
    }

    /**
     * Recebe String e separa seus dados, retornando um array de String para ser atrelado ao objeto.
     * @param s String contendo multiplos tipos de cozinha.
     * @return Array de String contendo diversos tipos de cozinha.
     */
    public static String[] parseTiposCozinha(String s) {
        int size = countChar(';', s) + 1;
        String[] type = new String[size];
        
        Scanner tmp = new Scanner(s);
        tmp.useDelimiter(";");

        for(int i = 0; i < size; i++) {
            type[i] = tmp.next();
        }
        
        tmp.close();
        return type;
    }

    /**
     * Recebe String e retorna um valor inteiro para ser atrelado ao objeto.
     * @param s String contendo uma faixa de preco. 
     * @return Valor da faixa de preco.
     */
    public static int parseFaixaPreco(String s) {
        return countChar('$', s);
    }

    /**
     * Recebe String e retorna true se restaurante estiver aberto e false se estiver fechado.
     * @param s String contendo status do restaurante.
     * @return Boolean de abertura do restaurante.
     */
    public static Boolean parseStatus(String s) {
        Boolean open = false;
        if(s.compareTo("true") == 0) {
            open = true;
        }
        return open;
    }

    /**
     * Recebe e separa uma String retornando um array de String com cada parte para ser atrelado ao ojeto. 
     * @param s String no formato "HH:mm-HH:mm".
     * @return Array de String com cada uma no formato "HH:mm".
     */
    public static String[] splitHora(String s) {
        String[] str = new String[2];
        Scanner tmp = new Scanner(s);
        tmp.useDelimiter("-");

        str[0] = tmp.next();
        str[1] = tmp.next();

        tmp.close();
        return str;
    }

    /**
     * Formata atributos de um objeto Restaurante em uma String.
     * @return String formatada contendo dados do Restaurante.
     */
    public String formatar() {
        String tiposCozinha = this.formatarTiposCozinha();
        String faixaPreco = this.formatarFaixaPreco();
        String aberto = this.formatarAberto();
        return String.format(Locale.US, "[%d ## %s ## %s ## %d ## %.1f ## %s ## %s ## %s-%s ## %s ## %s]",
            this.id, this.nome, this.cidade, this.capacidade, this.avaliacao, tiposCozinha, faixaPreco, this.horarioAbertura.formatar(), this.horarioFechamento.formatar(), this.dataAbertura.formatar(), aberto
        );
    }

    /**
     * Formata os elementos do array de String em nova String e retorna essa.
     * Ex. de formato: s = "[s0,s1,...,s(n-1)]".
     * @return String contendo todos os elementos do tiposCozinha do objeto.
     */
    private String formatarTiposCozinha() {
        int size = findSize();
        //int size = this.tiposCozinha.length;
        
        String tmp = "[";
        tmp += tiposCozinha[0];
        for(int i = 1; i < size; i++) {
            tmp += ",";
            tmp += tiposCozinha[i];
        }
        tmp += "]";
        
        return tmp;
    }

    /**
     * Converte o valor da faixaPreco para a mesma quantidade de '$' em uma String.
     * @return String formatada na faixa de preco.
     */
    private String formatarFaixaPreco() {
        String tmp = "";
        for(int i = 0; i < this.faixaPreco; i++) {
            tmp += "$";
        }
        return tmp;
    }

    /**
     * Formata uma String de acordo com o Boolean aberto do objeto.
     * O formato pode ser "true" ou "false" corespondente ao Boolean.
     * @return String contendo status de abertura do restaurante.
     */
    private String formatarAberto() {
        String tmp = "";
        if(this.aberto == true) {
            tmp = new String("true");
        }
        else {
            tmp = new String("false");
        }
        return tmp;
    }


    /**
     * Recebe um char e uma String e retorna a quantidade desses esncontrada na String.
     * @param c Caracteres a ser procurado.
     * @param s String em que pequisa sera feita.
     * @return Quantidade de caracteres encontrada.
     */
    private static int countChar(char c, String s) {
        int x = 0;
        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i) == c) {
                x++;
            }
        }
        return x;
    }

    /**
     * Encontra tamanho da string do objeto.
     * @return Quandidade de elementos no array de String.
     */
    private int findSize() {
        int x = 0;
        for(String s : this.tiposCozinha) {
            x++;
        }
        return x;
    }

    /**
     * Recebe uma String e retorna o valor em double correto dessa.
     * @param s String com valor a ser lido.
     * @return Double contendo valor representado na String.
     */
    private static double toDouble(String s) {
        Scanner tmp = new Scanner(s).useLocale(Locale.US);
        double x = tmp.nextDouble();
        tmp.close();
        return x;
    }
}

class ColecaoRestaurantes {
    private int tamanho;
    private Restaurante[] restaurantes;

    // construtor
    public ColecaoRestaurantes() {
        this.tamanho = 0;
        this.restaurantes = null;
    }
    public ColecaoRestaurantes(int tamanho, Restaurante[] restaurantes) {
        this.tamanho = tamanho;
        this.restaurantes = restaurantes;
    }


    /**
     * Retorna os dados formatados de um restaurante.
     * @param id Identificador do restaurante ser procurado.
     * @return Dados formatados do restaurante.
     */
    String getRestaurante(int id) {
        return this.restaurantes[id].formatar();
    }
    // getters
    Restaurante getRestauranteObj(int id) {
        return this.restaurantes[id];
    }
    // setters

    /**
     * Recebe um id e verifica se ele pertence ao array de Restaurantes.
     * @param id Valor a ser verificado.
     * @return Boolean se o Id e valido ou nao.
     */
    Boolean isValidId(int id) {
        Boolean testId = (id >= 0 && id < this.tamanho) ? true : false;
        return testId;
    }


    /**
     * Le um arquivo CSV e salva o tamanho e os dados guardados no objeto.
     * @param s Caminho do arquivo CSV a ser lido.
     */
    public void lerCsv(String s) {
        this.tamanho = contarLinhas(s);
        this.restaurantes = new Restaurante[tamanho];
        
        try (Scanner inputFile = new Scanner(new File(s))) {
            String str = inputFile.nextLine();
            for(int i = 0; inputFile.hasNext() && i < tamanho; i++) {
                str = inputFile.nextLine();
                this.restaurantes[i] = Restaurante.parseRestaurante(str);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Erro: File_Not_Found");
        }
    }
    

    /**
     * Le um arquivo CSV e salva e retorna os dados em um novo objeto ColecaoRestaurante.
     * @return Novo objeto ColecaoRestaurantes.
     */
    public static ColecaoRestaurantes lerCsv() {
        ColecaoRestaurantes r = new ColecaoRestaurantes();
        r.lerCsv("restaurantes.csv"); // Modo Final: /tmp/restaurantes.csv
        return r;
    }

    /**
     * Conta a quantidade de linhas ocupadas pelos dados do arquivo CSV.
     * @param s Caminho do arquivo a ser lido.
     * @return Numero de linhas do arquivo -1.
     */
    private static int contarLinhas(String s) {
        int lineCount = 0;
        try (Scanner file = new Scanner(new File(s))) {
            while(file.hasNext()) {
                lineCount++;
                file.nextLine();
            }
            lineCount = (lineCount > 0) ? lineCount-1 : 0;
        } catch (Exception e) {
            System.out.println("Erro: Erro ao abrir a Contagem");
        }
        return lineCount;
    }


    //
    private void writeSearchFile(int compareCounter, long execTime, String fileName) {
        try {
            BufferedWriter outputWriter = new BufferedWriter(new FileWriter(fileName));
            String str = String.format("851482\t%d\t%dns");
            outputWriter.write(str);
            outputWriter.close();
        } catch (Exception e) {
            System.out.println("Erro: Fail_to_Create_File");
        }
    }

    private void writeSortFile(int compareCounter, int swapCounter, long execTime, String fileName) {
        try {
            BufferedWriter outputWriter = new BufferedWriter(new FileWriter(fileName));
            String str = String.format("851482\t%d\t%d\t%dns", compareCounter, swapCounter, execTime);
            outputWriter.write(str);
            outputWriter.close();
        } catch (Exception e) {
            System.out.println("Erro: Fail_to_Create_File");
        }
    }

    /**
     * Troca a posicao de dois elementos do array de restaurantes
     * @param i min
     * @param j max
     */
    private void swap(int i, int j) {
        if(i < this.tamanho && j < this.tamanho) {
            Restaurante aux = restaurantes[j];
            restaurantes[j] = restaurantes[i];
            restaurantes[i] = aux;
        }
    }
    // throws Exeption / throws new Exeption(str);


    // Ex: 1 (Tp2) --> Facilitar Execucao
    public void printRestaurantes() {
        Scanner input = new Scanner(System.in);
        int searchId = input.nextInt();
        while(searchId != -1) {
            searchId--;
            if(this.isValidId(searchId)) {
                System.out.println(this.getRestaurante(searchId));
            }

            searchId = input.nextInt();
        }
        input.close();
    }


    /**
     * 
     * @param partSize
     */
    public void partialSelectionSort(int partSize) {
        long startTime = System.nanoTime();
        String strMin, strAux;
        int ifCounter = 0, swapCounter = 0;

        partSize = (partSize < this.tamanho) ? partSize : this.tamanho-1;
        for(int i=0; i < partSize; i++) {
            int min = i;
            //
            strMin = this.restaurantes[min].getNome();
            for(int j=(i+1); j < this.tamanho; j++) {
                //
                strAux = this.restaurantes[j].getNome();
                if(strMin.compareToIgnoreCase(strAux) > 0) {
                    min = j;
                    strMin = strAux;
                }
                ifCounter++;
            }
            swap(min, i);
            swapCounter++;
        }
        // Salvar em arquivo
        long execTime = (System.nanoTime() - startTime);
        writeSortFile(ifCounter, swapCounter, execTime, "matrícula_selecao_parcial.txt");
    }


    /**
     * 
     * @param k
     */
    public void partialQuickSort(int k) {
        long startTime = System.nanoTime();
        int counter[] = new int[2];
        partialQuickSort(0, tamanho-1, k, counter);
        long execTime = (System.nanoTime() - startTime);
        writeSortFile(counter[0], counter[1], execTime, "matrícula_quicksort_parcial.txt");
    }
    private void partialQuickSort(int esq, int dir, int k, int[] counter) {
        int i = esq, j = dir;
        Restaurante pivo = this.restaurantes[(esq+dir)/2];

        while(i <= j) {
            counter[0]++;
            while(restaurantes[i].getAvaliacaoToInt() < pivo.getAvaliacaoToInt() ||
            (restaurantes[i].getAvaliacaoToInt() == pivo.getAvaliacaoToInt() && restaurantes[i].getNome().compareTo(pivo.getNome()) < 0)) {
                i++;
                counter[0]++;
            }
            while(restaurantes[j].getAvaliacaoToInt() > pivo.getAvaliacaoToInt() ||
            (restaurantes[j].getAvaliacaoToInt() == pivo.getAvaliacaoToInt() && restaurantes[j].getNome().compareTo(pivo.getNome()) > 0)) {
                j--;
                counter[0]++;
            }
            if(i <= j) {
                counter[0]++;
                swap(i, j);
                counter[1]++;
                i++;
                j--;
            }
        }
        if(esq < j) {
            counter[0]++;
            partialQuickSort(esq, j, k, counter);
        }
        if(i < k && i < dir) {
            counter[0]++;
            partialQuickSort(i, dir, k, counter);
        }
    }
}

class Celula {
    Restaurante restaurante;
    Celula prox;

    Celula() {
        this(null);
    }
    Celula(Restaurante x) {
        this.restaurante = x;
        this.prox = null;
    }
}
class PilhaReg {
    private Celula topo;

    PilhaReg() {
        this.topo = null;
    }

    //getters
    //setters
    //--

    // empilhar
    public void inserir(Restaurante x) {
        Celula tmp = new Celula(x);
        tmp.prox = this.topo;
        this.topo = tmp;
        tmp = null;
    }

    // desempilhar
    public Restaurante remover() throws Exception {
        if(this.topo == null) {
            throw new Exception("Erro: Pilha Vazia");
        }
        Restaurante removido = this.topo.restaurante;
        Celula tmp = this.topo;
        this.topo = this.topo.prox;
        tmp.prox = null;
        tmp = null;
        return removido;
    }

    // leitura de instruções
    // i = inserir && r = remover
    public void leituraInput(ColecaoRestaurantes cr) throws Exception {
        Scanner sc = new Scanner(System.in);
        sc.useDelimiter(" ");

        while(sc.hasNext()) {
            String c = sc.next();

            if(c.charAt(0) == 'I') {
                int x = sc.nextInt();
                inserir(cr.getRestauranteObj(x));
            }
            else if(c.charAt(0) == 'R') {
                Restaurante tmp = remover();
                System.out.println("(R)" + tmp.getNome());
            }
        }
        sc.close();
    }
}

class Ex06 {
    private static ColecaoRestaurantes lista;
    private static PilhaReg pilha;
    public static void main(String[] args) {
        lista = ColecaoRestaurantes.lerCsv();

        pilha = new PilhaReg();

        Scanner sc = new Scanner(System.in);
        leituraRecursiva(sc);
        sc.close();
    }

    /**
     * Objetivo: ler as entradas e mostrar saidas na ordem inversa
     * Exemplo conceitual:(entradas: 10, 20, 30) (saida: 30, 20, 10)
     */
    public static void leituraRecursiva(Scanner sc) {
        if (sc.hasNext()) {
            // Entrada para mostrar dado do arquivo csv
            if (sc.hasNextInt()) {
                int searchId = sc.nextInt();
                searchId--;
                // Chamada recursiva
                leituraRecursiva(sc);

                // Mostra o restaurante
                if (lista.isValidId(searchId)) {
                    System.out.println(lista.getRestaurante(searchId));
                }
            }
            else {
                String comando = sc.next();
                if (comando.compareTo("I") == 0) {
                    // ler valor a ser inserido
                    if (sc.hasNextInt()) {
                        int x = sc.nextInt();
                        x--;
                        
                        // Executa insercao
                        if (lista.isValidId(x)) {
                            pilha.inserir(lista.getRestauranteObj(x));
                        }
                    }
                }
                else if (comando.compareTo("R") == 0) {
                    try {
                        Restaurante tmp = pilha.remover();
                        System.out.println("(R)" + tmp.getNome());
                    } catch (Exception e) {}
                }
                // Chamada recursiva
                leituraRecursiva(sc);
            }
        }
    }
}
