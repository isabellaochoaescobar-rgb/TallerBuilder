public class Pedido {
    private String platoPrincipal;
    private String bebida;
    private String postre;
    private String entrada;
    private String observaciones;

    private Pedido (Builder b){
        this.platoPrincipal = b.platoPrincipal;
        this.postre = b.postre;
        this.observaciones = b.observaciones;
        this.bebida = b.bebida;
        this.entrada = b.entrada;
    }

    public static class Builder {
        private String platoPrincipal;
        private String bebida;
        private String postre;
        private String entrada;
        private String observaciones;

        public Builder conPlatoPrincipal(String v){
            platoPrincipal=v;
            return this;
        }
        public Builder conBebida(String v){
            bebida = v;
            return this;
        }
        public Builder conPostre(String v){
            postre = v;
            return this;
        }
        public Builder conEntrada(String v){
            entrada = v;
            return this;
        }
        public Builder conObservaciones(String v){
            observaciones = v;
            return this;
        }

        public Pedido build(){
            if(platoPrincipal==null){
                throw new IllegalStateException("El pedido debe llevar un plato principal para ser tomado");
            }
            return new Pedido(this);
        }
    }

    @Override
    public String toString() {
        return "Pedido: " + platoPrincipal + (entrada != null ? ", Entrada: " + entrada : "") + (bebida != null ? ", Bebida:"+bebida:"")+(postre != null ? "Postre: "+postre:"")+(observaciones != null ? "Observaciones:"+observaciones:"");
    }



}
