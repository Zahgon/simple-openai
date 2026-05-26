package io.github.sashirestela.openai.common.function;

import io.github.sashirestela.cleverclient.util.CommonUtil;
import io.github.sashirestela.cleverclient.util.JsonUtil;
import io.github.sashirestela.openai.common.tool.Tool;
import io.github.sashirestela.openai.common.tool.ToolCall;
import io.github.sashirestela.openai.common.tool.ToolChoice;
import io.github.sashirestela.openai.common.tool.ToolChoiceOption;
import io.github.sashirestela.openai.exception.SimpleOpenAIException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

public class FunctionExecutor {

    private Map<String, FunctionDef> mapFunctions = new HashMap<>();

    public FunctionExecutor() {
    }

    public FunctionExecutor(List<FunctionDef> functions) {
        enrollFunctions(functions);
    }

    public List<Tool> getToolFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Tool> getToolFunctions(Object toolChoice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void enrollFunction(FunctionDef function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void enrollFunctions(List<FunctionDef> functions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T execute(String name, String arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> T execute(FunctionCall functionCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Run the 'execute()' method for a list of FunctionDefs.
     *
     * @param <R>            Specific type to gather the result. ToolMessage for ChatCompletion or
     *                       ToolOutput for Assistants.
     * @param toolCalls      Response from the model to call functions.
     * @param toolOutputItem BiFunction with two arguments: 'toolCallId' and 'result'. Returns a new R
     *                       object with those arguments.
     * @return List of R objects.
     */
    public <R> List<R> executeAll(List<ToolCall> toolCalls, BiFunction<String, String, R> toolOutputItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
