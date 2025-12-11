import components.map.Map;
import components.map.Map.Pair;
import components.program.Program;
import components.statement.Statement;
import components.statement.StatementKernel.Condition;

/**
 * Word.
 */
public class ProgramAndStatement {
    /**
     * Refactors the given {@code Statement} by renaming every occurrence of
     * instruction {@code oldName} to {@code newName}. Every other statement is
     * left unmodified.
     *
     * @param s
     *            the {@code Statement}
     * @param oldName
     *            the name of the instruction to be renamed
     * @param newName
     *            the new name of the renamed instruction
     * @updates s
     * @requires [newName is a valid IDENTIFIER]
     * @ensures <pre>
     * s = [#s refactored so that every occurrence of instruction oldName
     *   is replaced by newName]
     * </pre>
     */
    public static void renameInstruction(Statement s, String oldName, String newName) {
        switch (s.kind()) {
            case BLOCK: {

                int len = s.lengthOfBlock();
                for (int i = 0; i < len; i++) {
                    Statement rem = s.removeFromBlock(i);
                    renameInstruction(rem, oldName, newName);
                    s.addToBlock(i, rem);
                }
                break;
            }

            case IF: {

                Statement rem = s.newInstance();
                Condition iffy = s.disassembleIf(rem);
                renameInstruction(rem, oldName, newName);
                s.assembleIf(iffy, rem);

                break;
            }

            case IF_ELSE: {

                Statement rem = s.newInstance();
                Statement rem2 = s.newInstance();
                Condition iffy = s.disassembleIfElse(rem, rem2);
                renameInstruction(rem, oldName, newName);
                renameInstruction(rem2, oldName, newName);
                s.assembleIf(iffy, rem);

                break;
            }

            case WHILE: {

                Statement rem = s.newInstance();
                Condition will = s.disassembleWhile(rem);
                renameInstruction(rem, oldName, newName);
                s.assembleWhile(will, rem);

                break;
            }

            case CALL: {

                String rem = s.disassembleCall();
                if (rem.equals(oldName)) {
                    s.assembleCall(newName);
                } else {
                    s.assembleCall(rem);
                }

                break;
            }
        }
    }

    /**
     * Refactors the given {@code Program} by renaming instruction
     * {@code oldName}, and every call to it, to {@code newName}. Everything
     * else is left unmodified.
     *
     * @param p
     *            the {@code Program}
     * @param oldName
     *            the name of the instruction to be renamed
     * @param newName
     *            the new name of the renamed instruction
     * @updates p
     * @requires <pre>
     * oldName is in DOMAIN(p.context)  and
     * [newName is a valid IDENTIFIER]  and
     * newName is not in DOMAIN(p.context)
     * </pre>
     * @ensures <pre>
     * p = [#p refactored so that instruction oldName and every call
     *   to it are replaced by newName]
     * </pre>
     */
    public static void renameInstruction(Program p, String oldName, String newName) {
        Map<String, Statement> ctxt = p.newContext();
        Map<String, Statement> ctxt2 = p.newContext();
        Statement bdy = p.newBody();
        p.swapBody(bdy);

        p.swapContext(ctxt);
        int len = ctxt.size();
        for (int i = 0; i < len; i++) {
            Pair<String, Statement> s = ctxt.removeAny();
            if (s.key().equals(oldName)) {
                ctxt2.add(newName, s.value());
            } else {
                ctxt2.add(s.key(), s.value());
            }
        }
        p.swapContext(ctxt2);

        renameInstruction(bdy, oldName, newName);
        p.swapBody(bdy);
    }
}
