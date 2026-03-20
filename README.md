Diagrama UML
```mermaid
classDiagram
    class Transporte {
        <<abstract>>
        -String numSerie
        -double capacidadMax
        -double cargaActual
        -boolean estaDisponible
        -Mantenimiento diario
        +calcularTarifa() double
        +cargarPaquete(double) boolean
        +getCargaActual() double
        +getNumSerie() String
        +isEstaDisponible() boolean
        +setEstaDisponible(boolean) void
        +getDiario() Mantenimiento
    }

    class ICarga {
        <<interface>>
        +iniciarCargaRapida() void
    }

    class Furgonetas {
        -double tarifaBase
        -double consumoKm
        -double precioCombustible
        +calcularTarifa() double
    }

    class BicicletaElectrica {
        -double tarifaPorKm
        -double desgaste
        -double kmViaje
        +calcularTarifa() double
        +iniciarCargaRapida() void
    }

    class Dron {
        -double altitudVuelo
        -double pesoPaquete
        +calcularTarifa() double
        +iniciarCargaRapida() void
    }

    class Mantenimiento {
        -List~String~ registros
        +addRegistro(String) void
        +mostrarDiario() void
        +getRegistros() List
        +cantidadRegistros() int
    }

    class Sucursal {
        -String nombre
        -List~Transporte~ transportes
        +addTransporte(Transporte) void
        +removerTransporte(Transporte) void
        +buscarTransporte(String) Transporte
        +closeYReasignar(Sucursal) void
    }

    class GestorPedidos {
        -String rutaEntrada
        -String rutaSalida
        -List~Sucursal~ sucursales
        -List~String~ incidencias
        +procesarPedidos() void
        +generarReporte() void
    }

    class Pedido {
        -String idCliente
        -double peso
        -double distancia
        -String numSerieTransporte
        +getIdCliente() String
        +getPeso() double
        +getDistancia() double
        +getNumSerieTransporte() String
    }

    Transporte <|-- Furgonetas
    Transporte <|-- BicicletaElectrica
    Transporte <|-- Dron
    ICarga <|.. BicicletaElectrica
    ICarga <|.. Dron
    Transporte *-- Mantenimiento
    Sucursal o-- Transporte
    GestorPedidos o-- Sucursal
    GestorPedidos ..> Pedido
```

Maria
