(ns gitology.export
  (:require [gitology.core :as tavlen]
            [powerpack.export :as export]))

(defn ^:export export! [& _args]
  (-> tavlen/config
      export/export!))
