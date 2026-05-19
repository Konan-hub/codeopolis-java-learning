package de.htwsaar.esch.Codeopolis.DomainModel.Plants;

import java.util.Random;

/**
 * The `Conditions` class represents environmental conditions that affect plant growth.
 * It includes information about soil conditions, average summer temperature, and average winter temperature.
 */
public class Conditions {

	private float soilConditions;
	private float averageTemperatureSummer;
	private float averageTemperatureWinter;

	private boolean drought;
	private boolean pests;
	private boolean disease;
	
	/**
     * Constructs a new `Conditions` object with specified values for soil conditions and temperatures.
     *
     * @param soilConditions         The soil conditions affecting plant growth (a float value between 0.0 and 1.0).
     * @param averageTemperatureSummer The average summer temperature (in degrees Celsius).
     * @param averageTemperatureWinter The average winter temperature (in degrees Celsius).
     */
	public Conditions(float soilConditions,
	                  float averageTemperatureSummer,
	                  float averageTemperatureWinter,
	                  boolean drought,
	                  boolean pests,
	                  boolean disease) {

		this.soilConditions = soilConditions;
		this.averageTemperatureSummer = averageTemperatureSummer;
		this.averageTemperatureWinter = averageTemperatureWinter;
		this.drought = drought;
		this.pests = pests;
		this.disease = disease;
	}
	
    /**
     * Gets the soil conditions affecting plant growth.
     *
     * @return The soil conditions (a float value between 0.0 and 1.0).
     */
	public float getSoilConditions() {
		return soilConditions;
	}

    /**
     * Gets the average summer temperature.
     *
     * @return The average summer temperature (in degrees Celsius).
     */
	public float getAverageTemperatureSummer() {
		return averageTemperatureSummer;
	}

    /**
     * Gets the average winter temperature.
     *
     * @return The average winter temperature (in degrees Celsius).
     */
	public float getAverageTemperatureWinter() {
		return averageTemperatureWinter;
	}
	public boolean getDrought() {
		return drought;
	}

	public boolean getPests() {
		return pests;
	}

	public boolean getDisease() {
		return disease;
	}
	
	/**
	 * Factory method to create a new Conditions object with random values for all fields.
	 *
	 * @return A new Conditions object with random values.
	 */
	public static Conditions generateRandomConditions() {

		Random random = new Random();

		float soilConditions = random.nextFloat();
		float averageTemperatureSummer = random.nextFloat() * 30.0f;
		float averageTemperatureWinter = random.nextFloat() * 20.0f - 10.0f;

		boolean drought = random.nextFloat() < 0.25f;
		boolean pests = random.nextFloat() < 0.20f;
		boolean disease = random.nextFloat() < 0.15f;

		return new Conditions(
				soilConditions,
				averageTemperatureSummer,
				averageTemperatureWinter,
				drought,
				pests,
				disease
		);
	} // Fin de la
}
