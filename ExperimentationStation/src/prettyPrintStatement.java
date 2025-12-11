import components.simplewriter.SimpleWriter;
import components.statement.Statement;

public abstract class prettyPrintStatement implements Statement {
    /**
     * Pretty prints {@code this} to the given stream {@code out} {@code offset}
     * spaces from the left margin using
     * {@link components.program.Program#INDENT_SIZE Program.INDENT_SIZE} spaces
     * for each indentation level.
     *
     * @param out
     *            the output stream
     * @param offset
     *            the number of spaces to be placed before every nonempty line
     *            of output; nonempty lines of output that are indented further
     *            will, of course, continue with even more spaces
     * @updates out.content
     * @requires out.is_open and 0 <= offset
     * @ensures <pre>
     * out.content =
     *   #out.content * [this pretty printed offset spaces from the left margin
     *                   using Program.INDENT_SIZE spaces for indentation]
     * </pre>
     */
    @Override
    public void prettyPrint(SimpleWriter out, int offset) {
        switch (this.kind()) {
            case BLOCK: {

                // TODO - fill in case
                for (int i = 0; i < offset; i++) {
                    out.print(' ');
                }

                int len = this.lengthOfBlock();
                for (int i = 0; i < len; i++) {
                    Statement rem = this.removeFromBlock(i);
                    rem.prettyPrint(out, offset);
                    this.addToBlock(i, rem);
                }

                break;
            }
            case IF: {

                // TODO - fill in case

                Statement rem = this.newInstance();
                Condition iffy = this.disassembleIf(rem);

                out.println("IF " + iffy + " THEN");
                rem.prettyPrint(out, offset);
                out.println("END IF");

                this.assembleIf(iffy, rem);
                break;
            }
            case IF_ELSE: {

                // TODO - fill in case
                Statement rem = this.newInstance();
                Statement rem2 = this.newInstance();
                Condition iffy = this.disassembleIfElse(rem, rem2);

                out.println("IF " + iffy + " THEN");
                rem.prettyPrint(out, offset);
                out.println("ELSE");
                rem2.prettyPrint(out, offset);
                out.println("END IF");
                this.assembleIfElse(iffy, rem, rem2);

                break;
            }
            case WHILE: {

                // TODO - fill in case
                Statement rem = this.newInstance();
                Condition whilECoyote = this.disassembleWhile(rem);

                out.println("WHILE " + whilECoyote + " DO");
                rem.prettyPrint(out, offset);
                out.println("END WHILE");
                this.assembleIf(whilECoyote, rem);

                break;
            }
            case CALL: {

                // TODO - fill in case
                String cally = this.disassembleCall();
                out.println(cally);
                this.assembleCall(cally);
                break;
            }
            default: {
                // this will never happen...
                break;
            }
        }
    }
}
