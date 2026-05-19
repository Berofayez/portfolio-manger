package com.pluralsight.finance;

import java.util.ArrayList;

public class Portfolio {
    private String name;
    private String owner;
    ArrayList<Valuable> assets;

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        assets = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public ArrayList<Valuable> getAssets() {
        return assets;
    }

    public void setAssets(ArrayList<Valuable> assets) {
        this.assets = assets;
    }

    public void add(Valuable asset) {
        assets.add(asset);
    }

    public double getValue(){
        double netValue = 0;
        for (Valuable asset : assets){
            netValue += asset.getValue();
        }
        return netValue;
    }

    public Valuable getMostValuable(){
        double mostValuable = 0;
        Valuable mostValuableAsset = assets.get(0);
        for (Valuable asset : assets){
            if(asset.getValue() > mostValuable){
                mostValuable = asset.getValue();
                mostValuableAsset = asset;

            }
        }
        return mostValuableAsset;

    }

    public Valuable getLeastValuable(){
        double leastValuable = Double.MAX_VALUE;
        Valuable leastValuableAsset = assets.get(0);
        for (Valuable asset : assets){
            if(asset.getValue() < leastValuable){
                leastValuable = asset.getValue();
                leastValuableAsset = asset;

            }
        }
        return leastValuableAsset;

    }
}
