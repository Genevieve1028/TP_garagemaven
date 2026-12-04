package garages;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Représente une période de stationnement d'une voiture dans un garage.
 */
public class Stationnement {

	private final Date entree;
	private Date sortie;

	public Stationnement() {
		this.entree = new Date();
	}

	public Date getEntree() {
		return new Date(entree.getTime());
	}

	public Date getSortie() {
		return sortie == null ? null : new Date(sortie.getTime());
	}

	public boolean estEnCours() {
		return sortie == null;
	}

	public void terminer() {
		if (!estEnCours()) {
			throw new IllegalStateException("Le stationnement est déjà terminé.");
		}
		sortie = new Date();
	}

	@Override
	public String toString() {
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		String fin = estEnCours() ? "en cours" : "sortie=" + format.format(sortie);
		return "Stationnement{ entree=" + format.format(entree) + ", " + fin + " }";
	}
}
