
package Ufo50BugHunterSolverPackage;

import module java.base;

import static Ufo50BugHunterSolverPackage.CellContents.*;
import static Ufo50BugHunterSolverPackage.CellState.*;

public final class GridMaker
{

   private static String serialize(final PermitsHole cellContents)
   {
   
      return
         switch (cellContents)
         {
            case CellContents c -> GridMaker.serialize(c);
         }
         ;
   
   }

   private static String serialize(final CellContents cellContents)
   {
   
      return
         switch (cellContents)
         {
            case Vacant()                                               -> "_";
            case Player()                                               -> "P";
            case AntiEnergy(EnergyCount.Count1())                       -> "-1";
            case AntiEnergy(EnergyCount.Count2())                       -> "-2";
            case GoodEnergy(EnergyCount.Count1())                       -> "+1";
            case GoodEnergy(EnergyCount.Count2())                       -> "+2";
            case Enemy.InitialLarva()                                   -> "?l";
            case Enemy.BlueHigh(Enemy.Stage.RegressedLarva())           -> "Hl";
            case Enemy.BlueHigh(Enemy.Stage.Adult1())                   -> "Ha";
            case Enemy.BlueHigh(Enemy.Stage.Adult2())                   -> "HA";
            case Enemy.BlueHigh(Enemy.Stage.Egg())                      -> "Hg";
            case Enemy.BlueAnti(Enemy.Stage.RegressedLarva())           -> "Al";
            case Enemy.BlueAnti(Enemy.Stage.Adult1())                   -> "Aa";
            case Enemy.BlueAnti(Enemy.Stage.Adult2())                   -> "AA";
            case Enemy.BlueAnti(Enemy.Stage.Egg())                      -> "Ag";
            case Enemy.PurpleShield(Enemy.Stage.RegressedLarva())       -> "Sl";
            case Enemy.PurpleShield(Enemy.Stage.Adult1())               -> "Sa";
            case Enemy.PurpleShield(Enemy.Stage.Adult2())               -> "SA";
            case Enemy.PurpleShield(Enemy.Stage.Egg())                  -> "Sg";
            case Enemy.PurpleHole(Enemy.Stage.RegressedLarva())         -> "Ol";
            case Enemy.PurpleHole(Enemy.Stage.Adult1())                 -> "Oa";
            case Enemy.PurpleHole(Enemy.Stage.Adult2())                 -> "OA";
            case Enemy.PurpleHole(Enemy.Stage.Egg())                    -> "Og";
            case Enemy.RedSplit(Enemy.Stage.RegressedLarva())           -> "Xl";
            case Enemy.RedSplit(Enemy.Stage.Adult1())                   -> "Xa";
            case Enemy.RedSplit(Enemy.Stage.Adult2())                   -> "XA";
            case Enemy.RedSplit(Enemy.Stage.Egg())                      -> "Xg";
            case Enemy.RedPartnerHost(Enemy.Stage.RegressedLarva())     -> "Pl";
            case Enemy.RedPartnerHost(Enemy.Stage.Adult1())             -> "Pa";
            case Enemy.RedPartnerHost(Enemy.Stage.Adult2())             -> "PA";
            case Enemy.RedPartnerHost(Enemy.Stage.Egg())                -> "Pg";
            case Enemy.RedPartnerSidekick(Enemy.Stage.RegressedLarva()) -> "pl";
            case Enemy.RedPartnerSidekick(Enemy.Stage.Adult1())         -> "pa";
            case Enemy.RedPartnerSidekick(Enemy.Stage.Adult2())         -> "pA";
            case Enemy.RedPartnerSidekick(Enemy.Stage.Egg())            -> "pg";
         }
         ;
   
   }

   public static String serialize(final Grid grid)
   {
   
      final List<List<String>> serializedGrid = new ArrayList<>();
   
      for (int row = 0; row < Grid.ROWS; row++)
      {
      
         final List<String> newRow = new ArrayList<>();
      
         for (int column = 0; column < Grid.COLUMNS; column++)
         {
         
            final String cell =
               switch (grid.grid().get(row).get(column))
               {
                  case Cell(Flat(CellContents cellContents)) -> "_" + GridMaker.serialize(cellContents);
                  case Cell(Hole(PermitsHole cellContents))  -> "O" + GridMaker.serialize(cellContents);
               }
               ;
         
            newRow.add(cell);
         
         }
      
         serializedGrid.add(List.copyOf(newRow));
      
      }
   
      return
         serializedGrid
         	.stream()
         	.map
         	(
         		row ->
         			row
         				.stream()
         				.collect(Collectors.joining("\t"))
         	)
         	.collect(Collectors.joining("\n"))
         	;
   
   }

}
