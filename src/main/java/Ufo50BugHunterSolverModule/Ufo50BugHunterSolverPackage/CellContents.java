
package Ufo50BugHunterSolverPackage;

public sealed interface CellContents
{

   public record Vacant() implements CellContents {}
   public record Player() implements CellContents {}
   public record GoodEnergy(EnergyCount count) implements CellContents {}
   public record AntiEnergy(EnergyCount count) implements CellContents {}
   public sealed interface Enemy extends CellContents
   {
   
      public enum Type
      {
      
         BLUE_HIGH,
         BLUE_ANTI,
         PURPLE_SHIELD,
         PURPLE_HOLE,
         RED_SPLIT,
         RED_PARTNER,
         ;
      
      }
   
      public record Larva(Type type) implements Enemy {}
      public record Adult1(Type type) implements Enemy {}
      public record Adult2(Type type) implements Enemy {}
      public record Egg(Type type) implements Enemy {}
   
      Type type();
   
   }

}
