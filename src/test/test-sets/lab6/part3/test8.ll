; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %tobool = icmp ne i32 3, 0
  %lnot = xor i1 %tobool, true
  %lnot.ext = zext i1 %lnot to i32
  ret i32 %lnot.ext
}

