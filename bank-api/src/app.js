const express = require("express");
const cors = require("cors");
const accountRoutes = require("./routes/accountRoutes");
const authRoutes = require("./routes/authRoutes");

const app = express();

app.use(cors());
app.use(express.json());
app.use(accountRoutes);
app.use(authRoutes);

module.exports = app;
