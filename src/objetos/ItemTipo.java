package objetos;

public enum ItemTipo {
    // Recursos Zona Arrecife
    CUARZO,
    SILICIO,
    COBRE,

    // Recursos Zona Profunda
    PLATA,
    ORO,
    ACERO,
    DIAMANTE,
    MAGNETITA,

    // Recursos Zona Volcánica
    TITANIO,
    SULFURO,
    URANIO,

    // Recursos Nave Estrellada
    CABLES,
    PIEZAS_METAL,

    // Objetos de progresión y crafteo
    PIEZA_TANQUE,
    MODULO_PROFUNDIDAD,
    PLANO_NAVE,

    // Evitar intentar crear algo que ya se posee
    IMPOSIBLE
}
