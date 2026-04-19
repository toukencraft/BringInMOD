# BringIn

これは2025年エイプリルフールの[Craftmine](https://www.minecraft.net/ja-jp/article/the-craftmine-update)でHubからMineへアイテムを持ち込めるようにするMODです。


## 新しいタグ

バニラのタグに加えて、2つのタグを追加しました。
データパックなどを用いてアイテムにタグを付与してください。

なお`bringin:keep_on_death`を機能させるためには、キープインベントリを有効にする必要があります。

|タグ名|効果|
|---|---|
|`minecraft:carry_over`|MineからHubに戻った際に経験値に変換しないようにする|
|`bringin:bring_in`|HubからMineに持ち込めるようにする|
|`bringin:keep_on_death`|Mineで死亡した際もHubに持ち帰るようにする|


## 報酬が消えないように

バニラではMineからトロフィーなどの報酬を持ち帰ったとき、プレイヤーのHubでのインベントリが満杯だとアイテムを受け取れずに消えてしまいます。
このMODではインベントリから溢れたアイテムはHubにドロップするように変更します。
