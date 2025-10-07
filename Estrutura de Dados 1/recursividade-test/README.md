Em Java, um int é um tipo de dado de 32 bits, com um valor máximo de aproximadamente 2,147 bilhões.

A Série de Fibonacci atinge esse limite muito rapidamente:

O 46º termo da série de Fibonacci (F(46)) é 1.836.311.903. Esse valor ainda cabe em um int.

No entanto, o 47º termo (F(47)) é 2.971.215.073. Esse valor é maior que o valor máximo que um int pode armazenar, então ele irá causar um overflow (estouro de limite).

O 92º termo da sequência de Fibonacci é 7.540.113.804.746.346.429, que ainda se encaixa dentro do limite. No entanto, o 93º termo da sequência (12.200.160.415.121.876.738) já excede o valor máximo de um long, causando um overflow.

Para números maiores que o 92º termo, é necessário usar a classe java.math.BigInteger em Java, que pode lidar com números inteiros de tamanho arbitrário.

O único limite prático para o tamanho do número de Fibonacci que você pode calcular com BigInteger é a quantidade de memória RAM disponível no computador em que o programa está sendo executado.