
import json, zipfile, shutil, os, sys
w = r"C:/Users/Mirik9724/.minimax/sessions/mvs_f819521b5a8e40fb803204b5aeff8ca3/workspace"
for name in ("reeses-named.jar","sodium-extra-named.jar","modmenu-named.jar"):
    src = os.path.join(w,name)
    dst = os.path.join(w,name.replace(".jar","-dev.jar"))
    zin = zipfile.ZipFile(src)
    items = []
    for it in zin.infolist():
        data = zin.read(it.filename)
        if it.filename.endswith("fabric.mod.json"):
            j = json.loads(data.decode("utf-8"))
            j.pop("refmap",None)
            data = json.dumps(j, indent=2).encode("utf-8")
        elif "refmap" in it.filename and it.filename.endswith(".json"):
            continue
        items.append((it, data))
    zout = zipfile.ZipFile(dst,"w",zipfile.ZIP_DEFLATED)
    for it,data in items:
        zout.writestr(it, data)
    zout.close(); zin.close()
    print("wrote", dst, os.path.getsize(dst))
