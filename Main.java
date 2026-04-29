//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("AUTOMOTORA");
    int año =0;
    String patente = "";
    String marca,modelo;
    try {
        auto papu = new auto();
        Scanner teclado = new Scanner(System.in);
        System.out.println("ingrese Año: ");
        año= teclado.nextInt();
        System.out.println("ingrese patente: ");
        patente= teclado.next();
        System.out.println("ingrese modelo: ");
        modelo= teclado.next();
        System.out.println("ingrese marca" );
        marca = teclado.next();
        papu.setAño(año);
        papu.setPatente(patente);
        papu.setModelo(modelo);
        papu.setMarca(marca);


    } catch (Exception e) {
        System.out.println("ERROR: INGRESE BIEN LOS DATOS");
    }finally {
        System.out.println("fin del proceso");
    }
}

