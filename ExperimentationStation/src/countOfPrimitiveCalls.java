import components.statement.Statement;
import components.statement.StatementKernel.Condition;

public class countOfPrimitiveCalls {
    /**
     * Reports the number of calls to primitive instructions (move, turnleft,
     * turnright, infect, skip) in a given {@code Statement}.
     *
     * @param s
     *            the {@code Statement}
     * @return the number of calls to primitive instructions in {@code s}
     * @ensures <pre>
     * countOfPrimitiveCalls =
     *  [number of calls to primitive instructions in s]
     * </pre>
     */
    public static int countOfPrimitiveCalls(Statement s) {
        int count = 0;
        switch (s.kind()) {
            case BLOCK: {
                /*
                 * Add up the number of calls to primitive instructions in each
                 * nested statement in the BLOCK.
                 */

                // TODO - fill in case
                int len = s.lengthOfBlock();
                for (int i = 0; i < len; i++) {
                    Statement rem = s.removeFromBlock(i);
                    count += countOfPrimitiveCalls(rem);
                    s.addToBlock(i, rem);
                }

                break;
            }
            case IF: {
                /*
                 * Find the number of calls to primitive instructions in the
                 * body of the IF.
                 */

                // TODO - fill in case
                Statement rem = s.newInstance();
                Condition ifW = s.disassembleIf(rem);

                count += countOfPrimitiveCalls(rem);

                s.assembleIf(ifW, rem);

                break;
            }
            case IF_ELSE: {
                /*
                 * Add up the number of calls to primitive instructions in the
                 * "then" and "else" bodies of the IF_ELSE.
                 */

                // TODO - fill in case
                Statement rem = s.newInstance();
                Statement rem2 = s.newInstance();
                Condition ifW = s.disassembleIfElse(rem, rem2);

                count += (countOfPrimitiveCalls(rem) + countOfPrimitiveCalls(rem2));

                s.assembleIfElse(ifW, rem, rem2);

                break;
            }
            case WHILE: {
                /*
                 * Find the number of calls to primitive instructions in the
                 * body of the WHILE.
                 */

                // TODO - fill in case
                Statement rem = s.newInstance();
                Condition whilECoyote = s.disassembleWhile(rem);

                count += countOfPrimitiveCalls(rem);

                s.assembleIf(whilECoyote, rem);

                break;
            }
            case CALL: {
                /*
                 * This is a leaf: the count can only be 1 or 0. Determine
                 * whether this is a call to a primitive instruction or not.
                 */

                // TODO - fill in case
                String cally = s.disassembleCall();
                if (!cally.isEmpty()) {
                    count++;
                }
                s.assembleCall(cally);

                break;
            }
            default: {
                // this will never happen...can you explain why?
                break;
            }
        }
        return count;
    }

    /**
     * Refactors the given {@code Statement} so that every IF_ELSE statement
     * with a negated condition (NEXT_IS_NOT_EMPTY, NEXT_IS_NOT_ENEMY,
     * NEXT_IS_NOT_FRIEND, NEXT_IS_NOT_WALL) is replaced by an equivalent
     * IF_ELSE with the opposite condition and the "then" and "else" BLOCKs
     * switched. Every other statement is left unmodified.
     *
     * @param s
     *            the {@code Statement}
     * @updates s
     * @ensures <pre>
     * s = [#s refactored so that IF_ELSE statements with "not"
     *   conditions are simplified so the "not" is removed]
     * </pre>
     */
    public static void simplifyIfElse(Statement s) {
        switch (s.kind()) {
            case BLOCK: {

                // TODO - fill in case
                int len = s.lengthOfBlock();
                for (int i = 0; i < len; i++) {
                    Statement rem = s.removeFromBlock(i);
                    simplifyIfElse(rem);
                    s.addToBlock(i, rem);
                }

                break;
            }
            case IF: {

                // TODO - fill in case
                Statement rem = s.newInstance();
                Condition ifW = s.disassembleIf(rem);

                simplifyIfElse(rem);

                s.assembleIf(ifW, rem);

                break;
            }
            case IF_ELSE: {

                // TODO - fill in case
                Statement rem = s.newInstance();
                Statement rem2 = s.newInstance();
                Condition ifW = s.disassembleIfElse(rem, rem2);
                simplifyIfElse(rem);
                simplifyIfElse(rem2);

                switch (ifW) {
                    case NEXT_IS_NOT_EMPTY:
                        ifW = Condition.NEXT_IS_EMPTY;
                        s.assembleIfElse(ifW, rem2, rem);
                        break;
                    case NEXT_IS_NOT_ENEMY:
                        ifW = Condition.NEXT_IS_ENEMY;
                        s.assembleIfElse(ifW, rem2, rem);
                        break;
                    case NEXT_IS_NOT_FRIEND:
                        ifW = Condition.NEXT_IS_FRIEND;
                        s.assembleIfElse(ifW, rem2, rem);
                        break;
                    case NEXT_IS_NOT_WALL:
                        ifW = Condition.NEXT_IS_WALL;
                        s.assembleIfElse(ifW, rem2, rem);
                        break;
                    default:
                        s.assembleIfElse(ifW, rem, rem2);
                        break;
                }
                break;
            }
            case WHILE: {

                // TODO - fill in case
                Statement rem = s.newInstance();
                Condition whilECoyote = s.disassembleWhile(rem);

                simplifyIfElse(rem);

                s.assembleIf(whilECoyote, rem);

                break;

            }
            case CALL: {
                // nothing to do here...can you explain why?
                break;
            }
            default: {
                // this will never happen...can you explain why?
                break;
            }
        }
    }
}
