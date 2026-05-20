import json
from pathlib import Path
from urllib.request import Request, urlopen


try:
    url = "https://api.brawlify.com/v1/brawlers"
    req = Request(url, headers={"User-Agent": "Mozilla/5.0"})

    with urlopen(req) as response:
        data = json.loads(response.read().decode("utf-8"))
        brawlers = data["list"]

    Path("data/brawlers").mkdir(exist_ok=True)

    for brawler in brawlers:
        path = Path(f"data/brawlers/{brawler['id']}.json")
        path.write_text(json.dumps(brawler))

    print("Datos guardados correctamente")

except Exception as e:
    print("Error:", e)
