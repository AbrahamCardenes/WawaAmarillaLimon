package com.abrahamcardenes.lpa_data.jsons.staticapp

object StaticAppJsons {
    val listResponse200 = """
    {
      "Respuesta": {
        "Concesiones": {
          "Concesion": [
            {
              "Nombre": "Puerto - Hoya de La Plata",
              "Comercial": "12",
              "Color": "rgb(226, 0, 26)"
            },
            {
              "Nombre": "Mercado de Vegueta - Tres Palmas",
              "Comercial": "13",
              "Color": "rgb(185, 102, 161)"
            },
            {
              "Nombre": "Teatro - Tamaraceite",
              "Comercial": "L3",
              "Color": "rgb(188, 228, 246)"
            }
          ]
        }
      }
    }
    """.trimIndent()

    val detailResponse200 = """
    {
    "line": "13",
    "name": "Mercado de Vegueta - Tres Palmas",
    "color": "rgb(185, 102, 161)",
    "nodes": [
      "Mercado de Vegueta",
      "Tres Palmas"
    ],
    "variantsGo": [
      {
        "type": "A",
        "name": "Mercado de Vegueta - Tres Palmas",
        "color": "rgb(185, 102, 161)"
      }
    ],
    "variantsBack": [
      {
        "type": "B",
        "name": "Tres Palmas - Mercado de Vegueta",
        "color": "rgb(185, 102, 161)"
      }
    ],
    "stops": [
      {
        "number": "993",
        "name": "Mercado de Vegueta",
        "longitude": "-15.41300107",
        "latitude": "28.10265634",
        "node": "Mercado de Vegueta",
        "variants": [
          "A"
        ]
      },
      {
        "number": "936",
        "name": "Tres Palmas",
        "longitude": "-15.42283358",
        "latitude": "28.06985503",
        "node": "Mercado de Vegueta",
        "variants": [
          "A"
        ]
      },
      {
        "number": "936",
        "name": "Tres Palmas",
        "longitude": "-15.42283358",
        "latitude": "28.06985503",
        "node": "Tres Palmas",
        "variants": [
          "B"
        ]
      },
      {
        "number": "993",
        "name": "Mercado de Vegueta",
        "longitude": "-15.41300107",
        "latitude": "28.10265634",
        "node": "Tres Palmas",
        "variants": [
          "B"
        ]
      }
    ],
    "schedule": [
      {
        "node": "Mercado de Vegueta",
        "tipology": "De lunes a viernes",
        "time": "06:55",
        "color": "rgb(245, 245, 245)"
      },
      {
        "node": "Mercado de Vegueta",
        "tipology": "Sábado",
        "time": "08:05",
        "color": "rgba(0, 0, 0, 0)"
      },
      {
        "node": "Mercado de Vegueta",
        "tipology": "Domingo y festivo",
        "time": "07:50",
        "color": "rgb(245, 245, 245)"
      },
      {
        "node": "Tres Palmas",
        "tipology": "De lunes a viernes",
        "time": "06:10",
        "color": "rgb(245, 245, 245)"
      },
      {
        "node": "Tres Palmas",
        "tipology": "Sábado",
        "time": "07:10",
        "color": "rgb(245, 245, 245)",
        "variant": "F"
      },
      {
        "node": "Tres Palmas",
        "tipology": "Domingo y festivo",
        "time": "08:35",
        "color": "rgba(0, 0, 0, 0)"
      }
    ]
  }
    """.trimIndent()

    val detailResponse200WithEmptyLatituteLongitude = """
    {
    "line": "13",
    "name": "Mercado de Vegueta - Tres Palmas",
    "color": "rgb(185, 102, 161)",
    "nodes": [
      "Mercado de Vegueta",
      "Tres Palmas"
    ],
     "variantsGo": [],
    "variantsBack": [],
    "stops": [
      {
        "number": "993",
        "name": "Mercado de Vegueta",
        "longitude": "-15.41300107",
        "latitude": "",
        "node": "Mercado de Vegueta",
        "variants": [
          "A"
        ]
      },
      {
        "number": "936",
        "name": "Tres Palmas",
        "longitude": "",
        "latitude": "28.06985503",
        "node": "Tres Palmas",
        "variants": [
          "B"
        ]
      }
    ],
    "schedule": []
  }
    """.trimIndent()

    val detailResponse200WithWarningContent = """
    {
      "line": "12",
      "name": "Puerto - Hoya de La Plata",
      "color": "rgb(226, 0, 26)",
      "nodes": [
        "Puerto",
        "Hoya de La Plata"
      ],
      "variantsGo": [
        {
          "type": "A",
          "name": "Puerto - Hoya de La Plata",
          "color": "rgb(226, 0, 26)",
          "polyline": [
            "-15.4222092,28.1499949,0",
            "-15.4224029,28.1498208,0",
            "-15.4180881,28.0697332,0"
          ]
        }
      ],
      "variantsBack": [
        {
          "type": "B",
          "name": "Hoya de La Plata - Puerto",
          "color": "rgb(226, 0, 26)",
          "polyline": [
            "-15.4180906,28.0697528,0",
            "-15.4179942,28.0692205,0",
            "-15.4221886,28.1500155,0"
          ]
        }
      ],
      "stops": [
        {
          "number": "935",
          "name": "Manuel Becerra (Puerto)",
          "longitude": "-15.42225443",
          "latitude": "28.15000855",
          "node": "Puerto",
          "variants": [
            "A"
          ]
        },
        {
          "number": "934",
          "name": "Hoya de la Plata",
          "longitude": "-15.41803838",
          "latitude": "28.06973839",
          "node": "Hoya de La Plata",
          "variants": [
            "B"
          ]
        }
      ],
      "schedule": [
        {
          "node": "Puerto",
          "tipology": "De lunes a viernes",
          "time": "06:00",
          "color": "rgb(245, 245, 245)"
        },
        {
          "node": "Hoya de La Plata",
          "tipology": "De lunes a viernes",
          "time": "06:00",
          "color": "rgb(245, 245, 245)"
        }
      ],
      "warning": {
        "text": "Las líneas 9, 12 y L1 no circulan por la calle Córdoba por motivos de seguridad.",
        "header": "Líneas 9, 12 y L1 modifican sus recorridos en la calle Córdoba por seguridad",
        "affectedLines": "9, 12, L1"
      }
    }
    """.trimIndent()

    val detailResponse200WithEmptyWarning = """
    {
      "line": "12",
      "name": "Puerto - Hoya de La Plata",
      "color": "rgb(226, 0, 26)",
      "nodes": [
        "Puerto",
        "Hoya de La Plata"
      ],
      "variantsGo": [
        {
          "type": "A",
          "name": "Puerto - Hoya de La Plata",
          "color": "rgb(226, 0, 26)",
          "polyline": [
            "-15.4222092,28.1499949,0",
            "-15.4224029,28.1498208,0",
            "-15.4180881,28.0697332,0"
          ]
        }
      ],
      "variantsBack": [
        {
          "type": "B",
          "name": "Hoya de La Plata - Puerto",
          "color": "rgb(226, 0, 26)",
          "polyline": [
            "-15.4180906,28.0697528,0",
            "-15.4179942,28.0692205,0",
            "-15.4221886,28.1500155,0"
          ]
        }
      ],
      "stops": [
        {
          "number": "935",
          "name": "Manuel Becerra (Puerto)",
          "longitude": "-15.42225443",
          "latitude": "28.15000855",
          "node": "Puerto",
          "variants": [
            "A"
          ]
        },
        {
          "number": "934",
          "name": "Hoya de la Plata",
          "longitude": "-15.41803838",
          "latitude": "28.06973839",
          "node": "Hoya de La Plata",
          "variants": [
            "B"
          ]
        }
      ],
      "schedule": [
        {
          "node": "Puerto",
          "tipology": "De lunes a viernes",
          "time": "06:00",
          "color": "rgb(245, 245, 245)"
        },
        {
          "node": "Hoya de La Plata",
          "tipology": "De lunes a viernes",
          "time": "06:00",
          "color": "rgb(245, 245, 245)"
        }
      ],
      "warning": ""
    }
    """.trimIndent()
}
