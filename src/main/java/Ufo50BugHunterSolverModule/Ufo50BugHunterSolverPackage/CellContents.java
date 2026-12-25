
package Ufo50BugHunterSolverPackage;

public sealed interface CellContents
{

   public record Vacant() implements CellContents, PermitsHole, PermitsSprayed {}
   public record Player() implements CellContents, PermitsSprayed {}
   public record GoodEnergy(EnergyCount count) implements CellContents, PermitsSprayed {}
   public record AntiEnergy(EnergyCount count) implements CellContents, PermitsSprayed {}
   public static sealed interface Enemy extends CellContents
   {
   
      public record InitialLarva() implements Enemy {}
      public record BlueHigh(Stage stage) implements Enemy {}
      public record BlueAnti(Stage stage) implements Enemy {}
      public record PurpleShield(Stage stage) implements Enemy {}
      public record PurpleHole(Stage stage) implements Enemy {}
      public record RedSplit(Stage stage) implements Enemy {}
      public record RedPartnerHost(Stage stage) implements Enemy {}
      public record RedPartnerSidekick(Stage stage) implements Enemy, PermitsHole {}
      
      public static sealed interface Stage
      {
      
         public record RegressedLarva() implements Stage {}
         public record Adult1() implements Stage {}
         public record Adult2() implements Stage {}
         public record Egg() implements Stage {}
      
      }
   
   }

}
