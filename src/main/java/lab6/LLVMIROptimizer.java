package lab6;

import lab6.pass.CFG;
import lab6.pass.Pass;
import lab6.pass.constprop.ConstantPropagationPass;
import lab6.pass.deadcode.DeadCodePass;
import lab6.pass.unusedvar.UnusedVariablePass;
import org.bytedeco.llvm.LLVM.LLVMModuleRef;
import org.llvm4j.llvm4j.Module;
import org.llvm4j.optional.Option;

import java.io.File;

public class LLVMIROptimizer {
  private final LLVMModuleRef mod;
  private final CFG cfg;

  public LLVMIROptimizer(Module mod) {
    this.mod = mod.getRef();
    cfg = new CFG(this.mod);
    optimize();
  }

  public void dump(String outputPath) {
    new Module(mod).dump(Option.of(new File(outputPath)));
  }

  private void optimize() {
    Pass[] passes = {
        new ConstantPropagationPass(),
        new UnusedVariablePass(),
        new DeadCodePass(),
    };
//    for (int i = 0; i < 2; i++) {
//      for (Pass pass : passes) {
//        pass.accept(cfg);
//      }
//    }
//    new ConstantPropagationPass().accept(cfg);
//    new UnusedVariablePass().accept(cfg);
    new DeadCodePass().accept(cfg);
//    new ConstantPropagationPass().accept(cfg);
//    new UnusedVariablePass().accept(cfg);
//    while (true) {
//      boolean changed = false;
//      for (Pass pass : passes) {
//        changed |= pass.accept(cfg);
//      }
//      if (!changed) break;
////      break;
//    }
  }
}
