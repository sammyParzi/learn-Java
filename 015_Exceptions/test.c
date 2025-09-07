#include<stdio.h>
#include<string.h>

int main(void){
    char input[20] = "Hello";
    strcat(input, ": World");
    printf("%s\n", input);
    return 0;
}