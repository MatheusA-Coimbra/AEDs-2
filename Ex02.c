#include <stdio.h>
#include <stdlib.h>
#include <string.h>
//#include <stdbool.h>

// MyLib.h =================================================================================================================

// My bool
#define true 1
#define false 0
typedef int bool;
//--

// My string sizes ==> (1 Byte = 1 char)
#define SML_SIZE 32     // Small Size = 32 Bytes
#define MED_SIZE 64     // Medium Size = 64 Bytes
#define BIG_SIZE 128    // Big Size = 128 Bytes
#define MAX_SIZE 512    // Max Size = 512 Bytes
//--

/** */
char* new_string(int size) {
    char* str = malloc((size+1) * sizeof(char));
    if(str == NULL) {
        printf("ERRO: Memory Fail\n");
    } else {
        str[size] = '\0';
    }
    return str;
}

/** */
int my_strlen(char* s) {
    int i = 0;
    //printf("%s\n", s);
    while(s[i] != '\0' && s[i] != '\n') {
        i++;
    }
    return i;
}

// "My" Methods and Data Structures =================================|

// Estruturas Base =========================================================================================================

/**
 * Struct to simulate Class Data 
 */
typedef struct Data {
    int ano;
    int mes;
    int dia;
} Data;

/**
 * Struct to simulate Class Hora
 */
typedef struct Hora {
    int hora;
    int minuto;
} Hora;

/**
 * Struct to simulate Class Restaurante
 */
typedef struct Restaurante {
    int id;
    char* nome;     // MED_SIZE --> 64
    char* cidade;   // MED_SIZE --> 64
    int capacidade;
    double avaliacao;
    int n_tipos_cozinha;
    char** tipos_cozinha;   // char *Array[MED_SIZE]
    int faixa_preco;
    Hora horario_abertura;
    Hora horario_fechamento;
    Data data_abertura;
    bool aberto;
} Restaurante;

/**
 * Struct to simulate Class Colecao_Restaurantes
 */
typedef struct Colecao_Restaurantes {
    int tamanho;
    Restaurante** restaurantes;
} Colecao_Restaurantes;

// Metodos Free ============================================================================================================

/** */
void free_restaurante(Restaurante* r) {
    if(r != NULL) {
        // limpa strings
        free(r->nome);
        r->nome = NULL;
        free(r->cidade);
        r->cidade = NULL;

        // limpa cada string de um array de string
        for(int i=0; i < r->n_tipos_cozinha; i++) {
            free(r->tipos_cozinha[i]);
            r->tipos_cozinha[i] = NULL;
        }
        r->n_tipos_cozinha = 0; // seguranca adicional

        // limpa array de strings
        free(r->tipos_cozinha);
        r->tipos_cozinha = NULL;

        // remove "objeto" Restaurante
        free(r);
        r = NULL;
    } else {
        printf("Erro: \"Restaurante*\" is NULL\n");
    }
}

/** */
void free_colecao_restaurantes(Colecao_Restaurantes* colecao) {
    if(colecao != NULL) {
        // libera cada restaurante da colecao
        for(int i=0; i < colecao->tamanho; i++) {
            free_restaurante(colecao->restaurantes[i]);
            colecao->restaurantes[i] = NULL;    // NULL para garantia
        }
        colecao->tamanho = 0; // seguranca adicional

        // remove "objeto" Colecao_Restaurante
        free(colecao->restaurantes);
        colecao->restaurantes = NULL;
        free(colecao);
        colecao = NULL;
    } else {
        printf("Erro: \"Colecao_Restaurantes*\" is NULL\n");
    }
}
// Metodos Base ============================================================================================================

// Metodos de: Data =========================================================================================|

/** */
Data parse_data(char* s) {
    Data new_data = {.ano = 0, .mes = 0, .dia = 0};
    if(s == NULL) {
        printf("Error: String is NULL");
    } else {
        sscanf(s, "%d-%d-%d", &new_data.ano, &new_data.mes, &new_data.dia);
    }
    return new_data;
}

/** */
void formatar_data(Data* data, char* buffer) {
    sprintf(buffer, "%02d/%02d/%04d", data->dia, data->mes, data->ano);   
}

// Metodos de: HORA =========================================================================================|

/** */
Hora parse_hora(char* s) {
    Hora new_hora = {.hora = 0, .minuto = 0};
    if(s == NULL) {
        printf("Error: String is NULL");
    } else {
        sscanf(s, "%d:%d", &new_hora.hora, &new_hora.minuto);
    }
    return new_hora;
}

/** */
void formatar_hora(Hora* hora, char* buffer) {
    sprintf(buffer, "%02d:%02d", hora->hora, hora->minuto);
}

/** */
char** split_hora(char* s) {
    char** tmp = NULL;
    if(s == NULL) {
        printf("Error: String is NULL\n");
    } else {
        tmp = malloc(2 * sizeof(char*));
        if(tmp != NULL) {
            // reserva espaco para conteudo
            tmp[0] = malloc(SML_SIZE * sizeof(char));
            tmp[1] = malloc(SML_SIZE * sizeof(char));

            // separa a string
            sscanf(s, "%[^-]-%[^-]", tmp[0], tmp[1]);
        }
    }
    return tmp;
}

// Metodos de: RESTAURANTE ==================================================================================|

// Formatacoes Auxiliares: -----------------|
/** */
void formatar_tipos_cozinha(Restaurante* restaurante, char* buffer) {
    int index_id = 0, str_length = 0;
    // itera sobre o array de strings
    for(int i=0; i < restaurante->n_tipos_cozinha; i++) {
        str_length = my_strlen(restaurante->tipos_cozinha[i]);

        // copia string para outra na posicao correta
        for(int j=0; j < str_length; j++) {
            buffer[index_id] = restaurante->tipos_cozinha[i][j];
            index_id++;
        }
        // adiciona ',' ao final de cada string
        buffer[index_id++] = ',';
    }
    // corrige ultimo caractere e adiciona '\0'
    buffer[index_id-1] = '\0';
}

/** */
void formatar_faixa_preco(Restaurante* restaurante, char* buffer) {
    // utilizando sprintf
    if(restaurante->faixa_preco == 1) {
        sprintf(buffer, "$");
    }
    else if(restaurante->faixa_preco == 2) {
        sprintf(buffer, "$$");
    }
    else if(restaurante->faixa_preco == 3) {
        sprintf(buffer, "$$$");
    }
    else {
        sprintf(buffer, "$$$$");
    }

    /*
    // outra forma
    int i;
    for(i=0; i < restaurante->faixa_preco; i++) {
        buffer[i] = '$';
    }
    buffer[i] = '\0';
    */
}

/** */
void formatar_aberto(Restaurante* restaurante, char* buffer) {
    if(restaurante->aberto == true) {
        sprintf(buffer, "true");
    } else {
        sprintf(buffer, "false");
    }
}
//------------------------------------------ fim (Formatacoes Auxiliares)

// Parse auxiliares: -----------------------|
/** */
char** parse_tipos_cozinha(char* s) {
    int string_counter = 0, string_length = 0, substring_index = 0, substring_start = 0, substring_length = 0;
    char** tmp = NULL;
    if(s == NULL) {
        printf("Error: String is NULL\n");
    }
    else {
        //printf("%s\n", s);
        string_length = my_strlen(s);
        for(int i=0; i < string_length; i++) {
            if(s[i] == ';') {
                string_counter++;
            }
        }
        string_counter = string_counter + 2;  // reserva espaco as strings e uma string NULL de referencia
        
        tmp = malloc(string_counter * sizeof(char*));
        if(tmp != NULL) {
            for(int j=0; j <= string_length; j++) {
                // testa se chegou ao final da substring
                if(s[j] == ';' || s[j] == '\0') {
                    substring_length = j - substring_start;
                    
                    // reserva espaco na memoria para a tmp[j]
                    tmp[substring_index] = new_string(MED_SIZE); // malloc((substring_length + 1) * sizeof(char));
                    
                    // transfere strings
                    if(tmp[substring_index] != NULL) {
                        // copia os caracteres da substring para tmp[j]
                        for(int k=0; k < substring_length; k++) {
                            tmp[substring_index][k] = s[substring_start + k];
                        }
                        // "fecha" string
                        tmp[substring_index][substring_length] = '\0';
                        substring_index++;
                    }
                    
                    // prepara para proxima palavra
                    substring_start = j + 1;
                }
            }
            // Prepara flag indicando final do array de strings
            tmp[substring_index] = NULL;
        }
    }
    return tmp;
}

/** */
int parse_n_tipos_cozinha(char** tipos_cozinha) {
    int n = 0;
    for(int i=0; tipos_cozinha[i] != NULL; i++) {
        n++;
    }
    return n;
}

/** */
int parse_faixa_preco(char* s) {
    int length = 0, price_tag = 0;
    if(s == NULL) {
        printf("Error: String is NULL\n");
    } else {
        length = my_strlen(s);
        for(int i=0; i < length; i++) {
            if(s[i] == '$') {
                price_tag++;
            }
        }
    }
    return price_tag;
}

/** */
bool parse_abertura(char* s) {
    bool status = false;
    char* aux = "true";
    if(s == NULL) {
        printf("Error: String is NULL\n");
    } else {
        if(strcmp(s, aux) == 0) {
            status = true;
        }
    }
    return status;
}
//------------------------------------------

/** */
Restaurante* new_restaurante(int id, char* nome, char* cidade, int capacidade, double avaliacao, int n_tipos_cozinha, char** tipos_cozinha, int faixa_preco, Hora horario_abertura, Hora horario_fechamento, Data data_abertura, bool aberto) {
    Restaurante* novo_restaurante = malloc(1*sizeof(Restaurante));
    // Atribuicao de valores
    novo_restaurante->id = id;
    novo_restaurante->nome = nome;
    novo_restaurante->cidade = cidade;
    novo_restaurante->capacidade = capacidade;
    novo_restaurante->avaliacao = avaliacao;
    novo_restaurante->n_tipos_cozinha = n_tipos_cozinha;
    novo_restaurante->tipos_cozinha = tipos_cozinha;
    novo_restaurante->faixa_preco = faixa_preco;
    novo_restaurante->horario_abertura = horario_abertura;
    novo_restaurante->horario_fechamento = horario_fechamento;
    novo_restaurante->data_abertura = data_abertura;
    novo_restaurante->aberto = aberto;
    // retorno
    return novo_restaurante;
}

/** */
Restaurante* parse_restaurante(char* s) {
    Restaurante* r = NULL;

    // declara variaveis "primarias"
    int id = 0;
    char* nome = NULL;
    char* cidade = NULL;
    int capacidade = 0;
    double avaliacao = 0.0;
    int n_tipos_cozinha = 0;
    char** tipos_cozinha = NULL;
    int faixa_preco = 0;
    Hora horario_abertura = {.hora = 0, .minuto = 0};
    Hora horario_fechamento = {.hora = 0, .minuto = 0};
    Data data_abertura = {.ano = 0, .mes = 0, .dia = 0};
    bool aberto = false;

    // string auxiliares para leitura
    char* str_faixa_preco = new_string(SML_SIZE);
    char* str_horarios = new_string(SML_SIZE);
    char* str_tipos_cozinha = new_string(BIG_SIZE * 2);
    char* str_data = new_string(SML_SIZE);
    char* str_aberto = new_string(SML_SIZE);

    if(s == NULL) {
        printf("Error: String is NULL");
    }
    else {
        // reserva espaco na memoria para leitura
        nome = new_string(MED_SIZE);
        cidade = new_string(MED_SIZE);

        sscanf(s, "%d,%[^,],%[^,],%d,%lf,%[^,],%[^,],%[^,],%[^,],%[^,]",
        &id, nome, cidade, &capacidade, &avaliacao, str_tipos_cozinha, str_faixa_preco, str_horarios, str_data, str_aberto);
        // id,nome,cidade,capacidade,avaliacao,tipos_cozinha,faixa_preco,horario,data_abertura,aberto

        // parse retorna um array de strings
        tipos_cozinha = parse_tipos_cozinha(str_tipos_cozinha);
        n_tipos_cozinha = parse_n_tipos_cozinha(tipos_cozinha);

        // ler "$$$" e retorna a quantidade de '$'
        faixa_preco = parse_faixa_preco(str_faixa_preco);

        // ler "HH:mm-HH:mm" e separar em dois "HH:mm"
        char** split = split_hora(str_horarios);
        horario_abertura = parse_hora(split[0]);
        horario_fechamento = parse_hora(split[1]);
        
        // parse em string "YYYY-MM-DD"
        data_abertura = parse_data(str_data);
        
        // parse em string "true" ou "false" e retorna para tipo boolean
        aberto = parse_abertura(str_aberto);
        
        // recebe novo "objeto" Restaurante
        r = new_restaurante(id, nome, cidade, capacidade, avaliacao, n_tipos_cozinha, tipos_cozinha, faixa_preco, horario_abertura, horario_fechamento, data_abertura, aberto);

        // free/NULL nas stings "primarias"
        nome = NULL; cidade = NULL; tipos_cozinha = NULL;
        for(int i=0; i<2; i++) {
            free(split[i]);
            split[i] = NULL;
        }
        free(split); split = NULL;
    }
    // free && NULL nas strings auxiliares
    free(str_faixa_preco); str_faixa_preco = NULL;
    free(str_horarios); str_horarios = NULL;
    free(str_tipos_cozinha); str_tipos_cozinha = NULL;
    free(str_data); str_data = NULL;
    free(str_aberto); str_aberto = NULL;

    // retorno
    return r;
}

/** */
void formatar_restaurante(Restaurante* restaurante, char* buffer) {
    // prepara formatacao: tipos_cozinha
    char* strf_tc = new_string(BIG_SIZE);
    if(strf_tc!= NULL) { formatar_tipos_cozinha(restaurante, strf_tc); }
    // prepara formatacao: faixa_preco
    char* strf_fp = new_string(SML_SIZE);
    if(strf_fp != NULL) { formatar_faixa_preco(restaurante, strf_fp); }
    // prepara formatacao: horario_abertura
    char* strf_ha = new_string(SML_SIZE); Hora* hora_abertura = &restaurante->horario_abertura;
    if(strf_ha != NULL) { formatar_hora(hora_abertura, strf_ha); }
    // prepara formatacao: horario_fechamento
    char* strf_hf = new_string(SML_SIZE); Hora* hora_fechamento = &restaurante->horario_fechamento;
    if(strf_hf != NULL) { formatar_hora(hora_fechamento, strf_hf); }
    // prepara formatacao: data_abertura
    char* strf_da = new_string(SML_SIZE); Data* data = &restaurante->data_abertura;
    if(strf_da != NULL) { formatar_data(data, strf_da); }
    // prepara formatacao: aberto
    char* strf_ab = new_string(SML_SIZE);
    if(strf_ab != NULL) { formatar_aberto(restaurante, strf_ab); }

    sprintf(buffer, "[%d ## %s ## %s ## %d ## %.1lf ## [%s] ## %s ## %s-%s ## %s ## %s]",
    restaurante->id, restaurante->nome, restaurante->cidade, restaurante->capacidade, restaurante->avaliacao, strf_tc, strf_fp, strf_ha, strf_hf, strf_da, strf_ab);
    // [ id ## nome ## cidade ## capacidade ## avaliacao ## [tipos cozinha] ## faixa_preco ## horario_abertura-Horario_fechamento ## data_abertura ## aberto]

    // free valey
    free(strf_tc); strf_tc = NULL;
    free(strf_fp); strf_fp = NULL;
    free(strf_ha); strf_ha = NULL;
    free(strf_hf); strf_hf = NULL;
    free(strf_da); strf_da = NULL;
    free(strf_ab); strf_ab = NULL;
}

// Metodos de: COLECAO_RESTAURANTES ==|

// Metodos Auxiliares ---|
//** */
int contar_linhas(char* file_path) {
    int line_count = 0;
    char c = '\0';

    FILE* finput_file = fopen(file_path, "r");

    if(finput_file == NULL) {
        printf("Error: File not Found\n");
        line_count = -1;
    } else {
        do {
            c = fgetc(finput_file);
            if(c == '\n') {
                line_count++;
            }
        } while(c != EOF);
        // fecha arquivo
        fclose(finput_file);
        finput_file = NULL;
    }
    return (line_count-1);
}
//--

/** */
void ler_csv_colecao(Colecao_Restaurantes* colecao, char* path) {
    char* buffer = new_string(MAX_SIZE);
    colecao->tamanho = contar_linhas(path);

    if(colecao->tamanho < 1) {
        printf("Erro: File Empty\n");
    } else {
        colecao->restaurantes = malloc(colecao->tamanho * sizeof(Restaurante*));
        
        // ler arquivo csv
        FILE* input_file = fopen(path, "r");
        
        if(input_file == NULL) {
            printf("Erro: File not Found\n");
        } else {
            // remove linha com os items do arquivo csv
            fgets(buffer, MAX_SIZE, input_file);
            // ler e da parse nas linhas restantes
            for(int i=0; i < colecao->tamanho; i++) {
                buffer = fgets(buffer, MAX_SIZE, input_file);
                int length = my_strlen(buffer);
                buffer[length] = '\0';
                colecao->restaurantes[i] = parse_restaurante(buffer);
            }
            fclose(input_file);
            input_file = NULL;
        }
    }
    free(buffer);
    buffer = NULL;
}

/** */
Colecao_Restaurantes* ler_csv() {
    Colecao_Restaurantes* colecao = malloc(1 * sizeof(Colecao_Restaurantes));
    char file_path[MAX_SIZE] = { "restaurantes.csv" }; // Modo Final: /tmp/restaurantes.csv
    ler_csv_colecao(colecao, file_path);
    return colecao;
}

// Metodo Principal ========================================================================================================

// Casos de Teste ===========================================================================================|

// Main =====================================================================================================|

int main(void) {
    int size = 9000;
    /*
    Colecao_Restaurantes* colecao = ler_csv(); 
    char* buffer = new_string(MAX_SIZE);

    for(int i=0; i < colecao->tamanho; i++) {
        formatar_restaurante(colecao->restaurantes[i], buffer);
        printf("%s\n", buffer);
    }
    free(buffer);
    buffer = NULL;
    */

    Colecao_Restaurantes* colecao = NULL;
    char* buffer = NULL;

    int i=0;
    while(i <9999) {
        colecao = ler_csv(); 
        buffer = new_string(MAX_SIZE);

        for(int i=0; i < colecao->tamanho; i++) {
            formatar_restaurante(colecao->restaurantes[i], buffer);
            //printf("%s\n", buffer);
        }

        free(buffer);
        buffer = NULL;
        free_colecao_restaurantes(colecao);
        colecao = NULL;

        i++;
        //printf("%d\n", i);
    }

    return 0;
}


/*
    TO DO:
        1. Add free() code for Colecao_Restaurantes and all its methods [OK]
        2. Clean the code
        3. Test [OK~]
        4. Comment the code for documentation
        5. Do the rest of the exercises
*/