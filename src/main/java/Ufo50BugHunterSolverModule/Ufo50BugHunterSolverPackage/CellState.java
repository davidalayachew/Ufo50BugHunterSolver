
package Ufo50BugHunterSolverPackage;

public sealed interface CellState
{

   public record Hole(PermitsHole contents) implements CellState {}
   public record Flat(CellContents contents) implements CellState {}
   // public record High(CellContents contents) implements CellState {}
   // public record Sprayed(PermitsSprayed contents) implements CellState {}

}
