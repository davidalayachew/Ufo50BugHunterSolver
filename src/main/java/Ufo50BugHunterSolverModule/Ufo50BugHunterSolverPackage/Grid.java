
package Ufo50BugHunterSolverPackage;

import module java.base;

public record Grid(List<List<Cell>> grid)
{

   public sealed interface FetchResult
   {
   
      public record InTheBounds(int row, int column, Cell cell) implements FetchResult {}
      public record OutOfBounds(int row, int column) implements FetchResult {}
   
      int row();
      int column();
   
   }

   public static final int ROWS = 5;
   public static final int COLUMNS = 6;

   public Grid
   {
   
      Objects.requireNonNull(grid);
   
      grid.stream().forEach(Objects::requireNonNull);
   
      if (grid.size() != ROWS)
      {
      
         throw new IllegalStateException("Incorrect number of rows! rows = " + grid.size());
      
      }
   
      grid.stream().flatMap(List::stream).forEach(Objects::requireNonNull);
   
      if (grid.stream().mapToInt(List::size).anyMatch(size -> size != COLUMNS))
      {
      
         throw new IllegalStateException("Invalid number of columns! grid = " + grid);
      
      }
   
      final List<List<Cell>> unmodifiableCopy =
         grid
         	.stream()
         	.map(List::copyOf) //making unmodifiable copies of each row
         	.toList() //making an unmodifiable copy of the whole grid
         	;
   
      grid = unmodifiableCopy;
   
   }

   public FetchResult fetch(final int row, final int column)
   {
   
      if (!Grid.isInBounds(row, column))
      {
      
         return new FetchResult.OutOfBounds(row, column);
      
      }
   
      return new FetchResult.InTheBounds(row, column, this.grid().get(row).get(column));
   
   }

   private static boolean isInBounds(final int row, final int column)
   {
   
      return
         row >= 0
         && row < ROWS
         && column >= 0
         && column < COLUMNS
         ;
   
   }

}
