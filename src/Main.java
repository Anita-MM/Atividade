//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scan = new Scanner(System.in);
    System.out.println("Digite a sua idade");
    int idade = scan.nextInt();

    if(idade % 2 == 0){
        System.out.println("Sua idade é um numero par");
    }
    else{
        System.out.println("Sua idade não é um numero par");
    }
}
