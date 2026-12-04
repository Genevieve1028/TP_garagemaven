package garages;

/**
 * Représente un garage où les voitures peuvent être stationnées.
 */
public class Garage {

	/**
	 * Le nom du garage.
	 * Ce champ ne peut pas être null.
	 */
	private String name;

	public Garage(String name) {
		if (name == null) {
			throw new NullPointerException("le nom est marqué non-null mais est null");
		}
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null) {
			throw new NullPointerException("le nom est marqué non-null mais est null");
		}
		this.name = name;
	}

	@Override
	public String toString() {
		return "Garage(nom=" + name + ")";
	}
}
