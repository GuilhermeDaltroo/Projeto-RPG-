package com.exemplo.simulador.service;

import com.exemplo.simulador.model.TipoElemental;

public class CalculadoraElemental {

    public double calcularMultiplicador(TipoElemental atacante, TipoElemental defensor) {
        if (atacante == defensor) {
            return 1.0;
        }
        switch (atacante) {
            case FOGO:
                switch (defensor) {
                    case TERRA:
                    case AR:
                        return 1.5;
                    case AGUA:
                        return 0.7;
                    default:
                        return 1.0;
                }
            case AGUA:
                switch (defensor) {
                    case FOGO:
                    case TERRA:
                        return 1.5;
                    case AR:
                        return 0.7;
                    default:
                        return 1.0;
                }
            case TERRA:
                switch (defensor) {
                    case AGUA:
                    case AR:
                        return 1.5;
                    case FOGO:
                        return 0.7;
                    default:
                        return 1.0;
                }
            case AR:
                switch (defensor) {
                    case AGUA:
                    case TREVAS:
                        return 1.5;
                    case TERRA:
                        return 0.7;
                    default:
                        return 1.0;
                }
            case LUZ:
                switch (defensor) {
                    case TREVAS:
                        return 1.5;
                    case AR:
                        return 0.7;
                    default:
                        return 1.0;
                }
            case TREVAS:
                switch (defensor) {
                    case LUZ:
                        return 0.5;
                    case FOGO:
                    case AR:
                        return 1.5;
                    default:
                        return 1.0;
                }
            default:
                return 1.0;
        }
    }
}
