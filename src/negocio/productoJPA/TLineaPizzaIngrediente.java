package negocio.productoJPA;


public class TLineaPizzaIngrediente {

    private int pizzaId;
    private int ingredienteId;

    public TLineaPizzaIngrediente() {
    }

    public TLineaPizzaIngrediente(int pizzaId, int ingredienteId) {
        this.pizzaId = pizzaId;
        this.ingredienteId = ingredienteId;
    }

    public int getPizzaId() {
        return pizzaId;
    }

    public void setPizzaId(int pizzaId) {
        this.pizzaId = pizzaId;
    }

    public int getIngredienteId() {
        return ingredienteId;
    }

    public void setIngredienteId(int ingredienteId) {
        this.ingredienteId = ingredienteId;
    }


}
