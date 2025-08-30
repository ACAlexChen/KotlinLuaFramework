local table = {
  a = 'A',
  b = "B",
  c = {
    d = "D",
    e = "E",
    f = 1,
    g = 2.2
  },
  h = 7.8,
  i = true,
  j = {
    k = false
  }
}

print(std.serialization.json.stringify(table))
