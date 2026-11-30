   package com.sqelab.lab06;

   public class FeeDiscountCalculator {
       private static final int TIER_1_LIMIT = 30000;
       private static final int TIER_2_LIMIT = 60000;
       private static final int TIER_1_PERCENT = 5;
       private static final int TIER_2_PERCENT = 10;
       private static final int SIBLING_PERCENT = 5;

       public int calculateDiscount(int fee, boolean hasSibling) {
           if (fee < 0) {
               throw new IllegalArgumentException("Fee cannot be negative");
           }
           int percent = 0;
           if (fee >= TIER_2_LIMIT) {
               percent = TIER_2_PERCENT;
           } else if (fee >= TIER_1_LIMIT) {
               percent = TIER_1_PERCENT;
           }
           if (hasSibling) {
               percent += SIBLING_PERCENT;
           }
           return fee * percent / 100;
       }
   }