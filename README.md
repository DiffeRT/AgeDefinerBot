# 	AgeDefiner - A Java-Based Telegram Bot

Russian version is [here](README.ru.md)

[The bot](https://t.me/AgeDefinerBot) calculates the time span between two dates, such as a person's age or years of experience.

It also supports arithmetic operations on time spans, allowing users to add and subtract them.

The bot acts as a command interpreter and provides its own syntax for defining variables, calling functions, and evaluating expressions.

## Features, Syntax, and Examples

---

1) Defining User Variables

The general syntax is:

> -config _VarName_ = _Expression_ -m"_Description_"

where
- ***-config*** - a required keyword used to define a new user variable <br>
- ***VarName*** - a valid variable name (letters and digits only) <br>
- ***Expression*** - any valid expression consisting of calls to the Age() and Diff() functions, previously defined user variables, or a combination of these using arithmetic operators., e.g.: Age() - Diff() + Variable. Here is the grammar:
  - expression : factor ( ( '+' | '-' ) factor )*
  - factor     : var | func
  - func       : Age(date) | Diff(date, date)
  - var        : NAME
  - date       : dd.mm.yyyy
- ***-m*** - an optional parameter that must be immediately followed by a description enclosed in double quotes, with no intervening whitespace. The description helps identify the purpose of the variable. <br>

Example:

> _-config Neo = Age(02.09.1964) -m"Keanu Reeves's age"_ <br>
> _-config T800 = Age(30.07.1947) -m"Arnold Schwarzenegger's age"_ <br>
> _-config aDiff = Diff(02.09.1964, 30.07.1947) -m"Age difference between Arnold and Keanu"_

- ***Neo*** is a variable name (case-insensitive)
- ***Age(02.09.1964)*** is a function call (the date format is dd.mm.yyyy)
- ***-m"Keanu Reeves's age"*** is the description (an optional parameter, must be in quotes)

2) Using Variables and Functions

```
> Neo
Keanu Reeves's age:
  58 years 1 month 17 days //as of 19.10.2022
```

```
> aDiff
Age difference between Arnold and Keanu:
  17 years 1 month 3 days
```

```
> Diff(31.03.1999, 02.09.1964) -m"Age of Keanu Reeves on the Matrix release date"
Age of Keanu Reeves on the Matrix release date:
  34 years 6 months 29 days
```

The available functions are Age(d1) and Diff(d1, d2), where Age(d1) is shorthand for Diff(Now(), d1).

3) Adding and Subtracting Time Spans

```
> Diff(11.11.1918, 28.07.1914) + Diff(02.09.1945, 01.09.1939) -m"The combined duration of both world wars"
The combined duration of both world wars
  10 years 3 months 15 days
```

```
> T800 - Neo -m"Age difference between Arnold and Keanu"
Age difference between Arnold and Keanu:
  17 years 1 month 3 days
```

4) Multiline Input

```
> Neo
> Diff(31.03.1999, 02.09.1964) -m"Keanu Reeves's age when The Matrix was released"
Keanu Reeves's age:
  58 years 1 month 17 days //as of 19.10.2022
Keanu Reeves's age when The Matrix was released
  34 years 6 months 29 days
```

5) Additional Commands

_-show Neo_ - Show the value of Neo

_-show_ - Show all variables

_-delete aDiff_ - Delete the variable aDiff

_-delete -all_ - Delete all variables

### Running Locally

---

Before running the bot, you need to create your own bot on Telegram via [BotFather](https://t.me/BotFather) and obtain its token and username.
The configuration file should have the following format:

```
BOT_USER_NAME = <BotUserName>
BOT_TOKEN = <Token>
BASE_TIME_ZONE = <Your time zone in the format: GMT+03:00>
```
