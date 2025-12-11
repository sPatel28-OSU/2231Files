import components.statement.Statement;
import components.statement.StatementKernel.Condition;

/**
 * Utility class with method to count the number of calls to primitive
 * instructions (move, turnleft, turnright, infect, skip) in a given
 * {@code Statement}.
 *
 * @author Put your name here
 *
 */
public final class CountPrimitiveCalls {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private CountPrimitiveCalls() {
    }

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
                Condition iffy = s.disassembleIf(rem);

                count += countOfPrimitiveCalls(rem);

                s.assembleIf(iffy, rem);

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
                Condition iffy = s.disassembleIfElse(rem, rem2);

                count += countOfPrimitiveCalls(rem);
                count += countOfPrimitiveCalls(rem2);

                s.assembleIfElse(iffy, rem, rem2);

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

                s.assembleWhile(whilECoyote, rem);

                break;
            }
            case CALL: {
                /*
                 * This is a leaf: the count can only be 1 or 0. Determine
                 * whether this is a call to a primitive instruction or not.
                 */

                // TODO - fill in case
                String cally = s.disassembleCall();

                //move, turnleft, turnright, infect, skip
                switch (cally) {
                    case "move":
                    case "turnleft":
                    case "turnright":
                    case "infect":
                    case "skip":
                        count++;
                        break;
                    default:
                        break;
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
}
