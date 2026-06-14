import main.ast.core.Program;

import main.ast.declarations.Member;
import main.ast.declarations.Method;
import main.ast.declarations.MethodDecl;
import main.ast.declarations.Module;
import main.ast.declarations.Parameter;
import main.ast.declarations.Struct;
import main.ast.declarations.StructDecl;
import main.ast.declarations.TopLevelDecl;
import main.ast.declarations.Var;
import main.ast.declarations.VarDecl;
import main.ast.declarations.ModuleDecl;

import main.ast.statements.Block;

import main.ast.types.AccessModifier;
import main.ast.types.Type;

import main.visitor.Visitor;

import java.util.ArrayList;
import java.util.List;

public class PrintVisitor extends Visitor<Void> {
    private boolean firstLine = true;

    private void emit(String line) {
        if (!firstLine) {
            System.out.print("\n");
        }

        System.out.print(line);
        firstLine = false;
    }

    @Override
    public Void visit(Program program) {
        int moduleCount = 0;
        int structCount = 0;

        for (TopLevelDecl decl : program.getTopLevelDeclarations()) {
            if (decl instanceof ModuleDecl) {
                moduleCount++;
            } else if (decl instanceof StructDecl) {
                structCount++;
            }
        }

        emit("program [modules:" + moduleCount + " structs:" + structCount + "]");

        for (TopLevelDecl decl : program.getTopLevelDeclarations()) {
            if (decl instanceof ModuleDecl) {
                ((ModuleDecl) decl).getModule().accept(this);
            } else if (decl instanceof StructDecl) {
                ((StructDecl) decl).getStruct().accept(this);
            }
        }

        return null;
    }

    @Override
    public Void visit(Module module) {
        int methodCount = 0;
        int fieldCount = 0;

        for (Member member : module.getMembers()) {
            if (member instanceof MethodDecl) {
                methodCount++;
            } else if (member instanceof VarDecl) {
                fieldCount++;
            }
        }

        emit(tabs(1) + "module " + module.getName().getName()
                + " [methods:" + methodCount + " fields:" + fieldCount + "]");

        for (Member member : module.getMembers()) {
            if (member instanceof VarDecl) {
                printField((VarDecl) member, 2);
            } else if (member instanceof MethodDecl) {
                printMethod((MethodDecl) member, 2);
            }
        }

        return null;
    }

    @Override
    public Void visit(Struct struct) {
        int fieldCount = 0;

        for (Member member : struct.getMembers()) {
            if (member instanceof VarDecl) {
                fieldCount++;
            }
        }

        emit(tabs(1) + "struct " + struct.getName().getName()
                + " [fields:" + fieldCount + "]");

        for (Member member : struct.getMembers()) {
            if (member instanceof VarDecl) {
                printField((VarDecl) member, 2);
            }
        }

        return null;
    }

    private void printField(VarDecl varDecl, int indent) {
        Var var = varDecl.getVar();

        emit(tabs(indent)
                + "field "
                + var.getName().getName()
                + " "
                + typeToString(var.getType())
                + accessSuffix(varDecl.getAccessModifier()));
    }

    private void printMethod(MethodDecl methodDecl, int indent) {
        Method method = methodDecl.getMethod();

        emit(tabs(indent)
                + "method "
                + method.getName().getName()
                + " "
                + methodTypeToString(method)
                + accessSuffix(methodDecl.getAccessModifier())
                + " [statements:"
                + statementCount(method.getBody())
                + "]");
    }

    private String methodTypeToString(Method method) {
        List<String> argTypes = new ArrayList<>();

        for (Parameter parameter : method.getParameters()) {
            argTypes.add(typeToString(parameter.getType()));
        }

        String inputTypes;
        if (argTypes.isEmpty()) {
            inputTypes = "void";
        } else {
            inputTypes = String.join("*", argTypes);
        }

        return "(" + inputTypes + " -> " + typeToString(method.getReturnType()) + ")";
    }

    private int statementCount(Block body) {
        if (body == null || body.getStatements() == null) {
            return 0;
        }

        return body.getStatements().size();
    }

    private String typeToString(Type type) {
        if (type == null) {
            return "";
        }

        return type.getStr();
    }

    private String accessSuffix(AccessModifier accessModifier) {
        if (accessModifier == null) {
            return "";
        }

        return ":" + accessModifier.name().toLowerCase();
    }

    private String tabs(int count) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < count; i++) {
            result.append("        ");
        }

        return result.toString();
    }
}