from typing import Any
import json
from pathlib import Path
from urllib.request import Request, urlopen


try:
    url = "https://api.brawlify.com/v1/brawlers"
    req = Request(url, headers={"User-Agent": "Mozilla/5.0"})

    with urlopen(req) as response:
        data: dict[Any, Any] = json.loads(response.read().decode("utf-8"))
        brawlers: list[dict[Any, Any]] = data["list"]

    Path("data/brawlers").mkdir(exist_ok=True)

    for brawler in brawlers:
        # for some reason the legendary color is not a valid hex code
        fixed_color: str = brawler["rarity"]["color"]
        fixed_color = fixed_color.replace("v", "")
        brawler["rarity"]["color"] = fixed_color

        path = Path(f"data/brawlers/{brawler['id']}.json")
        path.write_text(json.dumps(brawler))

    print("Datos guardados correctamente")

except Exception as e:
    print("Error:", e)
