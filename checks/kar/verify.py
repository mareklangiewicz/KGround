"""Check the files the isolated consumer can select for each compile target."""
import json
from pathlib import Path
import subprocess
import sys


def verify(module, version, root):
    base = root / module / version
    archive = base / f"{module}-{version}.kar.xz"
    jvm = root / f"{module}-jvm" / version / f"{module}-jvm-{version}.module"
    metadata = base / f"{module}-{version}.module"
    variants = {v["name"]: v for v in json.loads(metadata.read_text())["variants"]}
    for target in ("js", "linuxX64"):
        files = variants[f"{target}ApiElements-published"]["files"]
        if [f["url"] for f in files] != [archive.name]:
            raise ValueError(f"{module} {target} does not select {archive}: {files}")
    link = variants["jvmApiElements-published"]["available-at"]
    if (base / link["url"]).resolve() != jvm.resolve() or link["version"] != version:
        raise ValueError(f"{module} JVM does not select {jvm}: {link}")
    for path in (metadata, archive, jvm, jvm.with_suffix(".jar")):
        subprocess.run(["gpg", "--batch", "--verify", f"{path}.asc", path], check=True)
    print(f"{module} {version}: {archive.name} ({archive.stat().st_size} bytes), {jvm.name}")


if __name__ == "__main__":
    for name in ("abcdk", "tuplek", "upue", "kground"):
        verify(name, sys.argv[2], Path(sys.argv[1]) / "pl/mareklangiewicz")
