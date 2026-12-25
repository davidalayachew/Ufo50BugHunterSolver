
package Ufo50BugHunterSolverPackage;

public sealed interface PermitsHole
	permits
		CellContents.Vacant,
		CellContents.Enemy.RedPartnerSidekick
{}
