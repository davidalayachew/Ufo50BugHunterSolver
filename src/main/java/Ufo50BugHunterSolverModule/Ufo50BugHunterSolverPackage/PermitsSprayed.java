
package Ufo50BugHunterSolverPackage;

public sealed interface PermitsSprayed
	permits
		CellContents.Vacant,
		CellContents.Player,
		CellContents.GoodEnergy,
		CellContents.AntiEnergy
{}
