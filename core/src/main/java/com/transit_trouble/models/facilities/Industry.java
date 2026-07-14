package com.transit_trouble.models.facilities;

import com.badlogic.gdx.Gdx;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.vehicles.Coordinate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Abstract base class for industrial facilities that produce or consume goods.
 * Handles production cycles, inventory management, and logging of operations using LibGDX.
 */
public abstract class Industry extends Facility {

    protected CargoType produces;
    protected List<CargoType> consumes;
    protected float productivity;
    protected Map<CargoType, Integer> storedInput;
    protected int storedOutput;
    protected List<GrassTile> tilesForStop;
    protected Stop stop;

    /** Internal timer to track production cycles. */
    private float productionTimer;

    /** The time required to complete one production cycle (in seconds). */
    private static final float PRODUCTION_CYCLE_TIME = 5.0f;

    /** The amount of goods produced and consumed in one cycle. */
    private static final int BATCH_SIZE = 10;

    /**
     * Default constructor for initializing collections.
     */
    public Industry(
            String id,
            Coordinate position,
            int width,
            int height,
            List<FacilityTile> occupiedTiles,
            CargoType produces,
            List<CargoType> consumes
    ) {
        super(id, position, width, height, occupiedTiles);

        this.produces = produces;
        this.consumes = consumes;

        this.storedInput = new HashMap<>();
        this.storedOutput = 0;
        this.productivity = 1.0f;
        this.productionTimer = 0f;
    }

    public Stop getStop() {
        return this.stop;
    }

    /**
     * Retrieves the specific type of cargo manufactured or extracted by this industry.
     *
     * @return The {@link CargoType} produced by this facility.
     */
    public CargoType getProduces() {
        return this.produces;
    }

    public float getProductivity(){ return this.productivity;}

    public Map<CargoType, Integer> getStoredInput(){ return this.storedInput;}

    public int getStoredOutput(){return this.storedOutput;}

    public List<CargoType>  getConsumes() {
        return this.consumes;
    }

    /**
     * Processes raw materials into finished goods based on elapsed time.
     * Checks if enough raw materials are available before producing.
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    public void processCargo(float deltaTime) {
        // Advance the timer based on time and current productivity
        productionTimer += deltaTime * productivity;

        // If a production cycle is completed
        if (productionTimer >= PRODUCTION_CYCLE_TIME) {
            productionTimer -= PRODUCTION_CYCLE_TIME;

            String industryName = this.getClass().getSimpleName() + " (" + id + ")";

            if (consumes == null || consumes.isEmpty()) {
                // If it's a primary producer (like a mine or forestry), just produce
                storedOutput += BATCH_SIZE;
                Gdx.app.log("Industry", "🏭 [" + industryName + "] Extracted " + BATCH_SIZE + " " + produces + ". In stock: " + storedOutput);
            } else {
                // If it's a factory, check if we have enough of ALL required inputs
                boolean hasEnoughInputs = true;
                CargoType missingCargo = null;

                for (CargoType requiredCargo : consumes) {
                    if (storedInput.getOrDefault(requiredCargo, 0) < BATCH_SIZE) {
                        hasEnoughInputs = false;
                        missingCargo = requiredCargo;
                        break;
                    }
                }

                // If we have enough inputs, consume them and produce the output
                if (hasEnoughInputs) {
                    for (CargoType requiredCargo : consumes) {
                        int currentAmount = storedInput.get(requiredCargo);
                        storedInput.put(requiredCargo, currentAmount - BATCH_SIZE);
                    }
                    storedOutput += BATCH_SIZE;
                    Gdx.app.log("Industry", "⚙️ [" + industryName + "] Successful production! Created " + BATCH_SIZE + " " + produces + ". In stock: " + storedOutput);
                } else {
                    Gdx.app.error("Industry", "⚠️ [" + industryName + "] Not enough raw materials! Missing: " + missingCargo + ". Production stopped.");
                }
            }
        }
    }

    /**
     * Updates the productivity level over time.
     * Keeps productivity within reasonable bounds (e.g., between 50% and 150%).
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    public void updateProductivity(float deltaTime) {
        // Simple algorithm to slowly normalize productivity back to 1.0
        if (productivity > 1.0f) {
            productivity -= 0.01f * deltaTime;
        } else if (productivity < 1.0f) {
            productivity += 0.01f * deltaTime;
        }

        // Clamp values to avoid extreme production speeds
        productivity = Math.max(0.5f, Math.min(productivity, 1.5f));
    }

    /**
     * Receives and stores raw materials delivered by a vehicle.
     *
     * @param cargo  The type of cargo being delivered.
     * @param amount The amount of cargo delivered.
     * @return {@code true} if the industry accepts this cargo, {@code false} otherwise.
     */
    public boolean deliverInput(CargoType cargo, int amount) {
        if (consumes != null && consumes.contains(cargo)) {
            storedInput.put(cargo, storedInput.getOrDefault(cargo, 0) + amount);
            // Boost productivity slightly when fresh materials arrive
            productivity = Math.min(1.5f, productivity + 0.05f);

            String industryName = this.getClass().getSimpleName() + " (" + id + ")";
            Gdx.app.log("Industry", "🚚 [" + industryName + "] Received delivery: " + amount + " " + cargo + ". Total stored: " + storedInput.get(cargo));

            return true;
        }
        return false;
    }

    /**
     * Provides manufactured goods to a waiting vehicle.
     *
     * @param maxAmount The maximum capacity the vehicle can take.
     * @return The actual amount of cargo successfully taken from the storage.
     */
    public int takeOutput(int maxAmount) {
        int amountToTake = Math.min(storedOutput, maxAmount);

        if (amountToTake > 0) {
            storedOutput -= amountToTake;
            String industryName = this.getClass().getSimpleName() + " (" + id + ")";
            Gdx.app.log("Industry", "📦 [" + industryName + "] Vehicle loaded with " + amountToTake + " " + produces + ". Remaining in stock: " + storedOutput);
        }
        return amountToTake;
    }


}