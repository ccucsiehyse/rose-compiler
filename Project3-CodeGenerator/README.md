# Project 3: Rose語言MIPS程式碼生成器

## 📋 專案概述

這是Rose語言編譯器的第三階段：**MIPS組合語言程式碼生成器 (Code Generator)**。本專案將前兩個階段產生的抽象語法樹(AST)轉換為可執行的MIPS組合語言，完成整個編譯器的最後一步。

## 🎯 主要功能

- ✅ AST遍歷與MIPS指令生成
- ✅ 變數記憶體管理與暫存器分配
- ✅ 控制流程 (if-else, for迴圈) 轉換
- ✅ 表達式計算與運算碼選擇
- ✅ 標籤生成與跳躍指令
- ✅ MIPS組合語言輸出

## 🗂️ 專案結構

Project 3分為兩個子專案：

### Project 3-1: 基礎程式碼生成器
- 支援基本語句：賦值、輸入輸出
- 算術表達式轉換
- 變數記憶體管理

### Project 3-2: 完整程式碼生成器  
- 支援控制結構：if-else條件語句
- 支援迴圈：for迴圈
- 完整的表達式處理：算術和邏輯運算

## 🖥️ MIPS目標平台

### 指令集特色
```
記憶體存取: lw, sw (load word, store word)
算術運算: add, sub, mult, div  
邏輯運算: and, or, not
比較跳躍: beq, bne, blt, ble, bgt, bge
分支跳躍: j, jal, jr
系統呼叫: syscall
```

### 暫存器使用策略
```
$v0: 系統呼叫協定 (讀取/輸出/終止)
$a0: 函數參數和系統呼叫參數
$t0-$t9: 臨時變數暫存器
$s0-$s7: 保存暫存器 (變數儲存)
```

## 🗂️ 檔案結構

```
Project3-CodeGenerator/
├── Phase3-1-BasicGenerator/      # 基礎程式碼生成器
│   ├── Rose.g4                 # 語法定義 (簡化版)
│   ├── sample.rose             # 測試程式
│   ├── output.asm              # 生成的MIPS碼
│   └── *.java                  # 相關Java類別
└── Phase3-2-CompleteGenerator/   # 完整程式碼生成器
    ├── Rose.g4                 # 完整語法定義
    ├── sample.rose             # 測試程式
    ├── program.asm             # 生成的MIPS碼
    └── *.java                  # 相關Java類別
```

## 🛠️ 編譯與執行

### 環境需求
- Java Development Kit (JDK 8+) 
- MARS Simulator (MIPS Assembler and Runtime Simulator)

### 操作步驟

1. **編譯程式碼生成器**
```bash
cd Project3-CodeGenerator/Phase3-1-BasicGenerator
antlr4 Rose.g4
javac *.java
```

2. **生成MIPS組合語言**
```bash
java Main sample.rose
# 輸出: output.asm
```

3. **使用MARS執行生成的程式碼**
```bash
# 開啟MARS模擬器
java -jar mars.jar output.asm

# 或在IDE中執行
# Run → Run Configuration → MIPS
```

## 📊 碼生成範例

### Project 3-1: 基礎範例

#### Rose程式 (sample.rose)
```rose
procedure is
declare
    S: integer;
    I: integer;
begin
    read I;
    S := 0;
    S := S + I;
    write S;
    exit;
end;
```

#### 生成的MIPS碼 (output.asm)
```assembly
    .data
S:  .word   0
I:  .word   0

    .text
main:
    # read I
    li      $v0, 5
    syscall
    la      $t0, I
    sw      $v0, 0($t0)
    
    # S := 0
    li      $t0, 0
    la      $t1, S
    sw      $t0, 0($t1)
    
    # S := S + I
    la      $t0, S
    lw      $t0, 0($t0)
    la      $t1, I
    lw      $t1, 0($t1)
    add     $t0, $t0, $t1
    la      $t1, S
    sw      $t0, 0($t1)
    
    # write S
    la      $t0, S
    lw      $t0, 0($t0)
    move    $a0, $t0
    li      $v0, 1
    syscall
    
    # exit
    li      $v0, 10
    syscall
```

### Project 3-2: 完整範例

#### Rose程式 (sample.rose)
```rose
procedure is
    declare
        N: integer;
        S: integer;
        I: integer;
begin
    read N;
    if N < 0 then
        write -1;
        exit;
    else
        S := 0;
    end if;
    for I in 1..N loop
        S := S + I;
    end for;
    write S;
end;
```

#### 生成的控制流程MIPS碼
```assembly
    .data
N:  .word   0
S:  .word   0
I:  .word   0

    .text
main:
    # read N
    li      $v0, 5
    syscall
    la      $t0, N
    sw      $v0, 0($t0)
    
# if N < 0
    la      $t0, N
    lw      $t0, 0($t0)
    li      $t1, 0
    blt     $t0, $t1, L1
    b       L2

L1: # then
    li      $t0, -1
    move    $a0, $t0
    li      $v0, 1
    syscall
    li      $v0, 10     # exit
    syscall
    b       L3

L2: # else  
    li      $t0, 0
    la      $t1, S
    sw      $t0, 0($t1)

L3: # end if
# for I in 1..N loop
    li      $t0, 1
    la      $t1, I
    sw      $t0, 0($t1)

L4: # for loop condition
    la      $t0, I
    lw      $t0, 0($t0)
    la      $t1, N
    lw      $t1, 0($t1)
    ble     $t0, $t1, L5
    b       L6

L5: # for body
    la      $t0, S
    lw      $t0, 0($t0)
    la      $t1, I
    lw      $t1, 0($t1)
    add     $t0, $t0, $t1
    la      $t1, S
    sw      $t0, 0($t1)
    
    # increment I
    la      $t0, I
    lw      $t0, 0($t0)
    add     $t0, $t0, 1
    la      $t1, I
    sw      $t0, 0($t1)
    b       L4

L6: # end for
    la      $t0, S
    lw      $t0, 0($t0)
    move    $a0, $t0
    li      $v0, 1
    syscall
    
    li      $v0, 10     # exit
    syscall
```

## 🔍 技術重點

### 程式碼生成策略
- **暫存器管理**: 使用臨時暫存器進行中間計算
- **記憶體管理**: 所有變數分配在.data段靜態記憶體中
- **標籤生成**: 為控制流程生成唯一的標籤名稱

## 🧪 測試案例

### Project 3-1 測試
1. **基本運算**: `A := X + Y * Z`
2. **嵌套表達式**: `B := (X + Y) * (Z - W)`
3. **輸入輸出**: `read X; write X + 1`

### Project 3-2 測試  
1. **條件語句**: `if X > 0 then ... else ... end if`
2. **for迴圈**: `for I in 1..10 loop ... end for`
3. **複雜邏輯**: `if X > 0 && Y < 10 then ...`

### 執行驗證
所有生成的MIPS程式都能在MARS模擬器中正確執行：
1. **編譯**: 無語法錯誤
2. **執行**: 輸出結果與預期一致

## 🔗 與前兩個專案的整合

Project 3完成了編譯器的最後環節：

1. **輸入**: Project 2生成的AST
2. **處理**: Visitor模式遍歷語法樹
3. **輸出**: MIPS組合語言
4. **驗證**: MARS模擬器執行

完整的編譯流程：
```
Rose程式碼 → (Lexer) → Tokens → (Parser) → AST → (Code Generator) → MIPS組合語言
```

## 🚀 專案成果

通過三個專案的循序漸進實現，成功構建了：
- ✅ **完整的編譯器工具鏈**
- ✅ **Rose語言到MIPS的代碼生成**
- ✅ **可執行的組合語言輸出**

---

**總覽**: 這三個專案展示了從詞法分析到程式碼生成的完整編譯器實現過程
