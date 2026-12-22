
package Ufo50BugHunterSolverPackage;

import module java.base;

public record Grid(List<List<Cell>> grid)
{

   public sealed interface SearchResult
   {
   
      public record Exists(int row, int column, Cell cell) implements SearchResult {}
      public record Absent(int row, int column) implements SearchResult {}
      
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

	

}
