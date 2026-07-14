    package com.transit_trouble.models.vehicles;

    import com.transit_trouble.screens.game.Asset;

    /**
     * A smaller capacity, but faster and cheaper to maintain bus type.
     */
    public class Minibus extends Bus {

        /**
         * Instantiates the minibus.
         *
         * @param id The unique identifier for this minibus.
         */
        public Minibus(String id) {
            super(id);
            this.baseSpeed = 2.6f;
            this.capacity = 20;
        }


        @Override
        public Asset getAsset() {
            return Asset.MINI_BUS;
        }
    }

