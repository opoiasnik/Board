const fs = require('fs');

if (fs.existsSync('.nx-workspace')) {
  process.exit(0);
}

fs.writeFileSync('.nx-workspace', '');
process.exit(0);

