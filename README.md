# Bai 1 - Tao JWT co ban cho he thong dat ve rap phim

## Phan 1 - Phan tich logic

JWT khong hop le vi token duoc ky bang mot secret key nhung lai duoc xac minh bang mot secret key khac. Voi thuat toan HMAC nhu HS256, cung mot key bi mat phai duoc dung cho ca hai buoc: tao chu ky khi phat hanh token va kiem tra chu ky khi nhan token.

Trong ma loi, `key` duoc dung de `signWith`, nhung luc parse lai dung `differentKey`. Chu ky tinh tu `differentKey` khong trung voi chu ky nam trong token, nen JJWT bao loi xac thuc. Cach sua la luu va tai su dung cung mot secret key on dinh cho qua trinh tao va xac minh JWT.

## Phan 2 - Chay chuong trinh

```bash
mvn compile exec:java
```

Ket qua se in JWT da tao, sau do xac minh thanh cong va in `subject`, `userId`, `roles` tu payload.
