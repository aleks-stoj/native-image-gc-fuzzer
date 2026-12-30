package nativeevents;

import org.graalvm.nativeimage.c.CContext;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

/**
 * The header file with the C declarations that are imported.
 * @see <a href="https://github.com/oracle/graal/blob/master/substratevm/src/com.oracle.svm.tutorial/src/com/oracle/svm/tutorial/CInterfaceTutorial.java">CInterfaceTutorial</a>
 * - example implementation
 */
public class EventHeader implements CContext.Directives {
    @Override
    public List<String> getHeaderFiles() {
        Path header = Paths.get("src" , "main", "c", "gc_header.h").toAbsolutePath();
        return Collections.singletonList("<" + header + ">");
    }
}
