package org.EXERCICE5;


public interface Empruntable {

    /**
     * Emprunte l'objet
     * @return true si l'emprunt réussit, false sinon
     */
    boolean emprunter();

    /**
     * Retourne l'objet
     * @return true si le retour réussit, false sinon
     */
    boolean retourner();

    /**
     * Vérifie si l'objet est actuellement emprunté
     * @return true si emprunté, false si disponible
     */
    boolean estEmprunte();

    /**
     * Obtient le titre de l'objet
     * @return le titre
     */
    String getTitre();
}