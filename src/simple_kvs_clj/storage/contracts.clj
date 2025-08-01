(ns simple-kvs-clj.storage.contracts)

(defprotocol Client
  "Protocol for storage operations."
  (obtain [this ^String key]
    "Retrieve the value associated with the given key.")
  (_set [this ^String key value]
    "Store the value under the given key.")
  (delete [this ^String key]
    "Remove the value associated with the given key."))
