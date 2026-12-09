[Setup]
AppName=HeroForge
AppVersion=1.0.0
AppPublisher=Javier y Octavian
DefaultDirName={autopf}\HeroForge
DefaultGroupName=HeroForge
OutputDir=instalador
OutputBaseFilename=HeroForge-1.0.0-setup
SetupIconFile=HeroForge\icono.ico
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible

[Languages]
Name: "es"; MessagesFile: "compiler:Languages\Spanish.isl"

[Tasks]
Name: "escritorio"; Description: "¿Crear acceso directo en el escritorio?"

[Files]
Source: "ejecutable\HeroForge\*"; DestDir: "{app}"; Flags: recursesubdirs

[Icons]
Name: "{group}\HeroForge"; Filename: "{app}\HeroForge.exe"
Name: "{group}\Desinstalar"; Filename: "{uninstallexe}"
Name: "{autodesktop}\HeroForge"; Filename: "{app}\HeroForge.exe"; Tasks: escritorio

[Run]
Filename: "{app}\HeroForge.exe"; Flags: postinstall nowait