package decision.interfaces;

import decision.Decision;
import decision.DecisionData;
import exceptions.DataStructureException;

public interface IDecisionModule {
    Decision makeDecision(DecisionData decisionData) throws DataStructureException;
}
