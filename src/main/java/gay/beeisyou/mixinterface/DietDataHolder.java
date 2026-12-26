package gay.beeisyou.mixinterface;

import gay.beeisyou.diet.DietData;

public interface DietDataHolder {
    DietData diet$get();
    void diet$set(DietData data);
}
