import dominio.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // dominio.CPU
        CPU cpu = new CPU();
        cpu.setType("AMD");
        cpu.setMemCache("96MB");
        cpu.setVelocidad("4.2GHz");
        cpu.setGeneracion("Séptima generación");
        cpu.setArquitectura("zen 7");
        cpu.setNucleo("8");

        // dominio.Caja
        Caja caja = new Caja();
        caja.setDimensiones("230 mm de ancho x 456 mm de fondo x 430 mm de altura. Peso: 4,3 kg");
        caja.setCompatibilidadSuperior("ATX y Micro ATX");
        caja.setConectividadCompleta("Acceso a 2 puertos USB 3.2 Gen 1 tipo A, 2 USB 3.0, 1 USB Tipo C de alta velocidad (USB 3.2 Gen 2)");

        // Disco Duro
        discoDuro disco = new discoDuro();
        disco.setTipo("ADATA SC610");
        disco.setCapacidad("2TB");
        disco.setVelocidadEscritura("500 MB/s");
        disco.setVelocidadLectura("550 MB/s");

        // Fuente de Alimentación
        fuenteAlimentacion fuente = new fuenteAlimentacion();
        fuente.setConectividad("1 cable conector ATX de 24 pines (24 pines)\\n\" + \"2 cables conectores ATX 12V/EPS12V de 8 pines (4+4 pines)\\n\" + \"1 cable conector PCIe de 8 pines (6+2 pines)\\n\" + \"1 cable conector 12V-2x6 (12+4 pines) de 600 W\\n\" + \"1 cable PCIe de 12V-2x6 (12+4 pines) a doble PCIe de 8 pines (6+2 pines)\\n\" + \"6 conectores SATA\\n\" + \"2 conectores PATA");
        fuente.setPotencia("1000W");
        fuente.setDimensiones("150 140 86");

        // dominio.Memoria
        Memoria memoria = new Memoria();
        memoria.setCAS("16");
        memoria.setCapacidad("2 x 16GB");
        memoria.setVelocidad("3200 MHz");
        memoria.setType("Forgeon Cyclone PLUS DDR4");

        // Placa Base
        PlacaBase placa = new PlacaBase();
        placa.setSocket("AM5");
        placa.setMemoriaMaxima("4 x DIMM DDR5, hasta 128 GB, Dual Channel");
        placa.setSlotsExpansion("1 x PCIe 4.0/3.0 x16, 1 x PCIe 4.0/3.0 x16 (x4), 2 x PCIe 4.0/3.0 x1");
        placa.setTamanyo("ATX");

        // Refrigeración
        Refrigeracion refrigeracion = new Refrigeracion();
        refrigeracion.setCompactible("Intel: LGA 115x/20xx(V3)/12xx/17xx y AMD: AM5/AM4/AM3(+)AM2(+)/FM2/FM1");
        refrigeracion.setTamanyo("394*120*27mm");
        refrigeracion.setVentiladores("3PCS");

        // Tarjeta Gráfica
        TarjetaGrafica grafica = new TarjetaGrafica();
        grafica.setDimensiones("Peso: 1,02 kg - Longitud: 304 mm - Profundidad: 50 mm - Altura: 126 mm");
        grafica.setTipo("ASUS PRIME GeForce RTX 5070 OC 12GB GDDR7 Reflex 2 RTX AI DLSS4");

        // Tarjeta de sonido
        TarjetaSonido sonido = new TarjetaSonido();
        sonido.setProcesador("Sound Core3D™");
        sonido.setDNR("DAC: 122 dB");

        //Visualiza los valores
        System.out.println("dominio.CPU \n");
        System.out.println(cpu.getType());
        System.out.println(cpu.getGeneracion());
        System.out.println(cpu.getNucleo());
        System.out.println(cpu.getMemCache());
        System.out.println(cpu.getVelocidad());

        System.out.println("\n dominio.Memoria RAM: \n");
        System.out.println(memoria.getType());
        System.out.println(memoria.getCapacidad());
        System.out.println(memoria.getVelocidad());
        System.out.println(memoria.getCAS());

        System.out.println("\n Motherboard: \n");
        System.out.println(placa.getSocket());
        System.out.println(placa.getSlotsExpansion());
        System.out.println(placa.getMemoriaMaxima());
        System.out.println(placa.getTamanyo());

        System.out.println("\n dominio.Caja: \n");
        System.out.println(caja.getDimensiones());
        System.out.println(caja.getCompatibilidadSuperior());
        System.out.println(caja.getConectividadCompleta());

        System.out.println("\n dominio.Refrigeracion: \n");
        System.out.println(refrigeracion.getTamanyo());
        System.out.println(refrigeracion.getCompactible());
        System.out.println(refrigeracion.getVentiladores());

        System.out.println("\n Fuente de alimentacion \n");
        System.out.println(fuente.getPotencia());
        System.out.println(fuente.getConectividad());
        System.out.println(fuente.getDimensiones());

        System.out.println("\n Tarjeta Grafica: \n");
        System.out.println(grafica.getTipo());
        System.out.println(grafica.getDimensiones());

        System.out.println("\n Disco Duro: \n");
        System.out.println(disco.getTipo());
        System.out.println(disco.getCapacidad());
        System.out.println(disco.getVelocidadEscritura());
        System.out.println(disco.getVelocidadLectura());

        System.out.println("\n Tarjeta de sonido: \n");
        System.out.println(sonido.getProcesador());
        System.out.println(sonido.getDNR());

    }
}