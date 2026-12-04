package garages;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Représente une voiture qui peut être stationnée dans des garages.
 */
public class Voiture {

	private final String immatriculation;
	private final Map<Garage, List<Stationnement>> stationnements = new LinkedHashMap<>();

	public Voiture(String immatriculation) {
		if (immatriculation == null) {
			throw new NullPointerException("immatriculation is marked non-null but is null");
		}
		this.immatriculation = immatriculation;
	}

	public String getImmatriculation() {
		return immatriculation;
	}

	@Override
	public String toString() {
		return "Voiture(immatriculation=" + immatriculation + ")";
	}

	/**
	 * Fait rentrer la voiture au garage
	 * Précondition : la voiture ne doit pas être déjà dans un garage
	 *
	 * @param g le garage où la voiture va stationner
	 * @throws IllegalStateException Si déjà dans un garage
	 */
	public void entreAuGarage(Garage g) throws IllegalStateException {
		Objects.requireNonNull(g, "g ne peut pas être null");
		if (estDansUnGarage()) {
			throw new IllegalStateException("La voiture est déjà dans un garage.");
		}
		stationnements.computeIfAbsent(g, garage -> new ArrayList<>()).add(new Stationnement());
	}

	/**
	 * Fait sortir la voiture du garage
	 * Précondition : la voiture doit être dans un garage
	 *
	 * @throws IllegalStateException si la voiture n'est pas dans un garage
	 */
	public void sortDuGarage() throws IllegalStateException {
		if (!estDansUnGarage()) {
			throw new IllegalStateException("La voiture n'est dans aucun garage.");
		}
		stationnements.values().stream()
				.map(stationnementsDuGarage -> stationnementsDuGarage.get(stationnementsDuGarage.size() - 1))
				.filter(Stationnement::estEnCours)
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("Aucun stationnement en cours."))
				.terminer();
	}

	/**
	 * Calcule l'ensemble des garages visités par cette voiture
	 *
	 * @return l'ensemble des garages visités par cette voiture
	 */
	public Set<Garage> garagesVisites() {
		return new LinkedHashSet<>(stationnements.keySet());
	}

	/**
	 * Détermine si la voiture est actuellement dans un garage
	 *
	 * @return vrai si la voiture est dans un garage, faux sinon
	 */
	public boolean estDansUnGarage() {
		return stationnements.values().stream()
				.anyMatch(stationnementsDuGarage ->
						stationnementsDuGarage.get(stationnementsDuGarage.size() - 1).estEnCours());
	}

	/**
	 * Pour chaque garage visité, imprime le nom de ce garage suivi de la liste des
	 * stationnements dans ce garage
	 * <br>
	 * Exemple :
	 *
	 * <pre>
	 * Garage(name=Universite Champollion Albi):
	 * 		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 * Garage(name=ISIS Castres):
	 * 		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 * 		Stationnement{ entree=13/11/2024, en cours }
	 * </pre>
	 *
	 * @param out l'endroit où imprimer (ex: System.out pour imprimer dans la
	 *            console)
	 */

	public void imprimeStationnements(PrintStream out) {
		Objects.requireNonNull(out, "out ne peut pas être null");
		stationnements.forEach((garage, stationnementsDuGarage) -> {
			out.println(garage + ":");
			stationnementsDuGarage.forEach(stationnement -> out.println("\t\t" + stationnement));
		});
	}

}
