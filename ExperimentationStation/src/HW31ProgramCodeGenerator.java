import components.map.Map;
import components.program.Program;
import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.statement.Statement;
import components.statement.StatementKernel.Condition;
import components.utilities.Reporter;

/**
 * Word.
 */
public abstract class HW31ProgramCodeGenerator implements Program {
    /**
     * Converts {@code Condition} into corresponding conditional jump
     * instruction byte code.
     *
     * @param c
     *            the {@code Condition} to be converted
     * @return the conditional jump instruction byte code corresponding to
     *         {@code c}
     * @ensures <pre>
     * conditionalJump =
     *  [conditional jump instruction byte code corresponding to c]
     * </pre>
     */
    private static Instruction conditionalJump(Condition c) {
        return null;
    }

    /**
     * Generates the sequence of virtual machine instructions ("byte codes")
     * corresponding to {@code s} and appends it at the end of {@code cp}.
     *
     * @param s
     *            the {@code Statement} for which to generate code
     * @param context
     *            the {@code Context} in which to find user defined instructions
     * @param cp
     *            the {@code Sequence} containing the generated code
     * @updates cp
     * @ensures <pre>
     * if [all instructions called in s are either primitive or
     *     defined in context]  and
     *    [context does not include any calling cycles, i.e., recursion] then
     *  cp = #cp * [sequence of virtual machine "byte codes" corresponding to s]
     * else
     *  [reports an appropriate error message to the console and terminates client]
     * </pre>
     */
    private static void generateCodeForStatement(Statement s,
            Map<String, Statement> context, Sequence<Integer> cp) {

        final int dummy = 0;

        switch (s.kind()) {
            case BLOCK: {

                int len = s.lengthOfBlock();
                for (int i = 0; i < len; i++) {
                    Statement rem = s.removeFromBlock(i);
                    generateCodeForStatement(rem, context, cp);
                    s.addToBlock(i, rem);
                }

                break;
            }
            case IF: {
                Statement b = s.newInstance();
                Condition c = s.disassembleIf(b);
                cp.add(cp.length(), conditionalJump(c).byteCode());
                int jump = cp.length();
                cp.add(cp.length(), dummy);
                generateCodeForStatement(b, context, cp);
                cp.replaceEntry(jump, cp.length());
                s.assembleIf(c, b);
                break;
            }
            case IF_ELSE: {

                Statement b = s.newInstance();
                Statement b1 = s.newInstance();
                Condition c = s.disassembleIfElse(b, b1);
                cp.add(cp.length(), conditionalJump(c).byteCode());
                int jump = cp.length();
                cp.add(cp.length(), dummy);
                generateCodeForStatement(b, context, cp);
                int j2 = cp.length();
                cp.add(cp.length(), dummy);
                generateCodeForStatement(b1, context, cp);
                cp.replaceEntry(j2, cp.length());
                cp.replaceEntry(jump, cp.length());

                s.assembleIfElse(c, b, b1);

                break;
            }
            case WHILE: {

                Statement b = s.newInstance();
                Condition c = s.disassembleWhile(b);

                int j2 = cp.length();
                cp.add(cp.length(), conditionalJump(c).byteCode());
                int jump = cp.length();
                cp.add(cp.length(), dummy);
                generateCodeForStatement(b, context, cp);
                cp.add(cp.length(), dummy);
                cp.replaceEntry(cp.length(), j2);
                cp.replaceEntry(jump, cp.length());

                s.assembleWhile(c, b);

                break;
            }
            case CALL: {

                // TODO - fill in case
                String c = s.disassembleCall();
                if (context.hasKey(c)) {
                    Map.Pair<String, Statement> one = context.remove(c);
                    generateCodeForStatement(one.value(), context, cp);
                    context.add(one.key(), one.value());
                } else {
                    try {
                        Instruction ins = Instruction.valueOf(c);
                        int ans = ins.byteCode();
                        cp.add(cp.length(), ans);
                    } catch (IllegalArgumentException e) {
                        Reporter.assertElseFatalError(false,
                                "Error: Undefined instruction: " + c);
                    }

                }

                s.assembleCall(c);

                break;
            }
            default: {
                // nothing to do here: this will never happen...
                break;
            }
        }

    }

    /**
     * Generates and returns the sequence of virtual machine instructions ("byte
     * codes") corresponding to {@code this}.
     *
     * @return the compiled program
     * @ensures <pre>
     * if [all instructions called in this are either primitive or
     *     defined in this.context]  and
     *    [this does not include any calling cycles, i.e., recursion] then
     *  generatedCode =
     *   [the sequence of virtual machine "byte codes" corresponding to this]
     * else
     *  [reports an appropriate error message to the console and terminates client]
     * </pre>
     */
    @Override
    public Sequence<Integer> generatedCode() {
        Sequence<Integer> ans = new Sequence1L<Integer>();
        Statement b = this.newBody();
        Map<String, Statement> c = this.newContext();
        this.swapBody(b);
        this.swapContext(c);
        generateCodeForStatement(b, c, ans);
        ans.add(ans.length(), Instruction.HALT.byteCode());
        this.swapBody(b);
        this.swapContext(c);

        return ans;
    }
}
