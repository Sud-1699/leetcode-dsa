class ParkingSystem {
    Map<Integer, Integer> spaces = new HashMap<>();

    public ParkingSystem(int big, int medium, int small) {
        spaces.put(1, big);
        spaces.put(2, medium);
        spaces.put(3, small);
    }
    
    public boolean addCar(int carType) {
        if(spaces.get(carType) == 0)
            return false;

        spaces.put(carType, spaces.getOrDefault(carType, 0) - 1);
        return true;
    }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */